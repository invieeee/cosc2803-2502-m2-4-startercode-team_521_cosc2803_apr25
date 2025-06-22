package app;

import java.util.ArrayList;

import io.javalin.http.Context;
import io.javalin.http.Handler;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Example Index HTML class using Javalin
 * <p>
 * Generate a static HTML page using Javalin
 * by writing the raw HTML into a Java String object
 *
 * @author Timothy Wiley, 2023. email: timothy.wiley@rmit.edu.au
 * @author Santha Sumanasekara, 2021. email: santha.sumanasekara@rmit.edu.au
 */
public class PageST3A implements Handler {

    // URL of this page relative to http://localhost:7001/
    public static final String URL = "/page3A.html";

    @Override
    public void handle(Context context) throws Exception {
        // Create a simple HTML webpage in a String
          String html = "<!DOCTYPE html>";

          html = html + "<html>";

        // Add some Head information
        html = html + "<head>" + 
               "<title>Similar Stations</title>";
        html = html + "<meta charset=\"utf-8\">";
        // Add some CSS (external file)
        html = html + "<link rel='stylesheet' type='text/css' href='common.css' />";
        html = html + "</head>";

        // Add the body
        html = html + "<body>";

        // Add the topnav
        // This uses a Java v15+ Text Block
        html = html + """
            <div class='topnav'>
                <a href='/'>Homepage</a>
                <a href='mission.html'>Our Mission</a>
		        <a href="equipment.html">Climate Equipment</a>
                <a href='page2A.html'>Weather Stations</a>
                <a href='page2B.html'>Climate Metrics</a>
                <a href='page2C.html'>Climate Data Quality</a>
                <a href='page3A.html'>Similar Stations</a>
                <a href='page3B.html'>Similar Metrics</a>
                <a href='page3C.html'>Impact Metrics</a>
            </div>
        """;

        // Add header content block
        html = html + """
            <div class='header'>
                <h1>Similarities In Weather Stations (Subtask 3A)</h1>
                <h4>This tool allows you to have a deeper view of the issue 'climate change' happening at various territories by comparing a single (reference) weather station
                with other similar weather stations over two periods of time. You can select a reference weather station, choose a climate metric (such as humidity or temperature) and number of stations you wish
                to compare the reference station with as well as the two date ranges. The results displays the reference station and similar weather stations with the chosen metric compared
                over two different periods of time (the ones that you have chosen). The rate of change and difference between the rates of change is also given.</h4>
            </div>
        """;

        // Add Div for page Content
        html = html + "<div class='content'>";

        // Add HTML for the page content
        
        html = html + "<div style= 'display: flex;'>";
        html = html + "<div style= 'text-align: left; width: 35%; background-color: #e0f7fa; padding: 20px; margin: 10px 10px; position: relative; box-shadow:0 0 5px grey;'>";

        html = html + "<h3>Filter & Sort</h3>";
        
        //html for form
        html = html + "<form action='/page3A.html' method='post'>";

        html = html + "<button type='reset' style='position: absolute; top: 10px; right: 10px;'>Reset</button>";

        //JDBC Connection
        JDBCConnection jdbc = new JDBCConnection();
        
        html = html + "   <div class='form-group'>";
        html = html + "      <label for='metric_drop'>Select the metric (Dropdown) </label>";
        html = html + "      <select id='metric_drop' name='metric_drop'>";

        html = html + jdbc.getMetrics();

        html = html + "      </select>";
        html = html + "   </div>";

        html = html + "   <div class='form-group'>";
        html = html + "      <label for='station_drop'>Select the station (Dropdown) </label>";
        html = html + "      <select id='station_drop' name='station_drop'>";

        ArrayList<String> stations = jdbc.getStations();

        for (String station: stations) {
            html = html + "<option>" + station + "</option>";
        }

        html = html + "      </select>";
        html = html + "   </div>";

        html = html + "<div class='form-group'>";
        html = html + "<label for='numWS_textbox'>Select the no. of stations to compare with (Textbox)</label>";
        html = html + "<input class='form-control' id='numWS_textbox' name='numWS_textbox'>";
        html = html + "</div>";

        html = html + "<h3>First Date Range</h3>";

        html = html + "<div class='form-group'>";
        html = html + "<label for='start1_date'>Select first start date (Date) </label>";
        html = html + "<input type='date' id='start1_date' name='start1_date' min='1970-01-01' max='2020-12-09'>";
        html = html + "</label>";
        html = html + "</div>";

        html = html + "<div class='form-group'>";
        html = html + "<label for='end1_date'>Select first end date (Date) </label>";
        html = html + "<input type='date' id='end1_date' name='end1_date' min='1970-01-01' max='2020-12-09'>";
        html = html + "</label>";
        html = html + "</div>";

        html = html + "<h3>Second Date Range</h3>";

        html = html + "<div class='form-group'>";
        html = html + "<label for='start2_date'>Select second start date (Date) </label>";
        html = html + "<input type='date' id='start2_date' name='start2_date' min='1970-01-01' max='2020-12-09'>";
        html = html + "</label>";
        html = html + "</div>";

        html = html + "<div class='form-group'>";
        html = html + "<label for='end2_date'>Select second end date (Date) </label>";
        html = html + "<input type='date' id='end2_date' name='end2_date' min='1970-01-01' max='2020-12-09'>";
        html = html + "</label>";
        html = html + "</div>";

        html = html + "</br><button type='submit'>Submit</button>";

        html = html + "</form>";

        html = html + "</div>";

        html = html +"<div style='display:flex; flex-direction:column; flex-grow:8;'>";

        String metric_drop = context.formParam("metric_drop");
        String station_drop = context.formParam("station_drop");
        String numWS_textbox = context.formParam("numWS_textbox");
        String start1_date = context.formParam("start1_date");
        String end1_date = context.formParam("end1_date");
        String start2_date = context.formParam("start2_date");
        String end2_date = context.formParam("end2_date");

        if (metric_drop == null || station_drop == null || numWS_textbox == null || numWS_textbox == "" || start1_date == null || end1_date == null || start2_date == null ||
        end2_date == null) {
            html = html + "<h2><i>No Results to shown for table 1</i></h2>";
        } else {
            html = html + "<h3>Table 1</h3>";
            html = html + "<table border='1' style='border-collapse: collapse;''>";
            html = html + "<tr>";
            html = html + "<th>Weather Station</th>";
            html = html + "<th>Average " + metric_drop + " from " + start1_date + " to " + end1_date + "</th>";
            html = html + "<th>Average " + metric_drop + " from " + start2_date + " to " + end2_date + "</th>";
            html = html + "<th>%Change</th>";
            html = html + "<th>Difference</th>";
            html = html + "</tr>";
            html = html + getWS3HTML(metric_drop, station_drop, start1_date, end1_date, start2_date, end2_date, numWS_textbox);
            html = html + "</table>";
            html = html + "</br>";
        }

        html = html +"</div>";

        // Close Content div
        html = html + "</div>";

        // Footer
       html = html + """
            <div class='footer'>
                <h2 style='text-align:left;'>What would you like to see next...</h2>
                <div style='display:flex; flex-direction: row; gap: 20px; text-align:left;'>
                <div style='display:flex; flex-direction: column;'>
                <a href='/'>Homepage</a></br>
                <a href='mission.html'>Our Mission</a></br>
		        <a href="equipment.html">Climate Equipment</a></br>
                <a href='page2A.html'>Weather Stations</a></br>
                <a href='page2B.html'>Climate Metrics</a></br>
                </div></br>
                <div style='display:flex; flex-direction: column;'>
                <a href='page2C.html'>Climate Data Quality</a></br>
                <a href='page3A.html'>Similar Stations</a></br>
                <a href='page3B.html'>Similar Metrics</a></br>
                <a href='page3C.html'>Impact Metrics</a></br>
                </div>
                </div>
            </div>
        """;

        // Finish the HTML webpage
        html = html + "</body>" + "</html>";
        

        // DO NOT MODIFY THIS
        // Makes Javalin render the webpage
        context.html(html);
    }

    public String getWS3HTML(String metric_drop, String station, String start1, String end1, String start2, String end2, String numWS) {

        String html = "";

        // Setup the variable for the JDBC connection
        Connection connection = null;

        try {
            // Connect to JDBC database
            connection = DriverManager.getConnection(JDBCConnection.DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String metric = "";

            if (metric_drop.equals("Humidity")){
                metric = "(Humid00 + Humid03 + Humid06 + Humid09 + Humid12 + Humid15 + Humid18 + Humid21)";
            }
            else if (metric_drop.equals("Cloud Amount")){
                metric = "(OKTA00 + OKTA03 + OKTA06 + OKTA09 + OKTA12 + OKTA15 + OKTA18 + OKTA21)";
            }
            else {
                metric = "ws." + metric_drop;
            }

            // The Query
            String query1 = "";
            query1 += "WITH Averages AS(SELECT l.name,";
            query1 += "AVG(CASE WHEN ws.date BETWEEN '" + start1 + "' AND '" + end1 + "' THEN " + metric + " ELSE NULL END) AS avgref1,";
            query1 += "AVG(CASE WHEN ws.date BETWEEN '" + start2 + "' AND '" + end2 + "' THEN " + metric + " ELSE NULL END) AS avgref2 ";
            query1 += "FROM location l JOIN weatherstation ws ON l.site = ws.stationid WHERE l.name = '" + station + "' GROUP BY l.name),";
            query1 += "Rate AS (SELECT (((avgref2-avgref1)/avgref1)*100) AS rateref FROM Averages),";
            query1 += "Difference AS (SELECT (rateref-rateref) AS diff FROM Rate)";
            query1 += "SELECT a.name, a.avgref1, a.avgref2, r.rateref, d.diff FROM Averages a JOIN Rate r JOIN Difference d;";

            // Get Result
            ResultSet results = statement.executeQuery(query1);
            System.out.println(results);

            double change = 0;

            while (results.next()) {
                String ws = results.getString("name");
                double avg1 = results.getDouble("avgref1");
                double avg2 = results.getDouble("avgref2");
                change = results.getDouble("rateref");
                double difference = results.getDouble("diff");

                html = html + "<tr>";
                html = html + "<td>" + ws + "</td>";
                html = html + "<td>" + String.format("%.2f", avg1) + "</td>";
                html = html + "<td>" + String.format("%.2f", avg2) + "</td>";
                html = html + "<td>" + String.format("%.2f%%%n", change) + "</td>";
                html = html + "<td>" + String.format("%.2f%%%n", difference) + "</td>";
                html = html + "</tr>";
            
            }

            String query2 = "";
            query2 += "WITH Averages AS(SELECT l.name,";
            query2 += "AVG(CASE WHEN ws.date BETWEEN '" + start1 + "' AND '" + end1 + "' THEN " + metric + " ELSE NULL END) AS avgref1,";
            query2 += "AVG(CASE WHEN ws.date BETWEEN '" + start2 + "' AND '" + end2 + "' THEN " + metric + " ELSE NULL END) AS avgref2 ";
            query2 += "FROM location l JOIN weatherstation ws ON l.site = ws.stationid GROUP BY l.name),";
            query2 += "Rate AS (SELECT name, (((avgref2-avgref1)/avgref1)*100) AS rateref FROM Averages),";
            query2 += "Difference AS (SELECT name, (" + change + "-rateref) AS diff FROM Rate WHERE diff IS NOT NULL)";
            query2 += "SELECT a.name, a.avgref1, a.avgref2, r.rateref, d.diff FROM Averages a ";
            query2 += "JOIN Rate r ON r.name=a.name JOIN Difference d ON d.name=a.name ORDER BY r.rateref LIMIT "+ numWS +";";

            ResultSet results2 = statement.executeQuery(query2);
            System.out.println(results2);

            while (results.next()) {
                String ws = results.getString("name");
                double avg1 = results.getDouble("avgref1");
                double avg2 = results.getDouble("avgref2");
                double change1 = results.getDouble("rateref");
                double difference1 = results.getDouble("diff");

                html = html + "<tr>";
                html = html + "<td>" + ws + "</td>";
                html = html + "<td>" + String.format("%.2f", avg1) + "</td>";
                html = html + "<td>" + String.format("%.2f", avg2) + "</td>";
                html = html + "<td>" + String.format("%.2f%%%n", change1) + "</td>";
                html = html + "<td>" + String.format("%.2f%%%n", difference1) + "</td>";
                html = html + "</tr>";
            
            }

            // Close the statement because we are done with it
            statement.close();
        } catch (SQLException e) {
            // If there is an error, lets just pring the error
            System.err.println(e.getMessage());
        } finally {
            // Safety code to cleanup
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                // connection close failed.
                System.err.println(e.getMessage());
            }
        }

        return html;
    }

}
