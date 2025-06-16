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
        String html = "<html>";

        // Add some Head information
        html = html + "<head>" + 
               "<title>Similar Stations</title>";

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
                <h1>Similarities In Weather Stations</h1>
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
        html = html + "<label for='numWS_textbox'>Select the number of stations to compare with (Textbox)</label>";
        html = html + "<input class='form-control' id='numWS_textbox' name='numWS_textbox'>";
        html = html + "</div>";

        html = html + "<div class='form-group'>";
        html = html + "<label for='start1_date'>Select the first start date (Dropdown) </label>";
        html = html + "<input type='date' id='start1_date' name='start1_date' min='1970-01-01' max='2020-12-09'>";
        html = html + "</label>";
        html = html + "</div>";

        html = html + "<div class='form-group'>";
        html = html + "<label for='end1_date'>Select the first end date (Dropdown) </label>";
        html = html + "<input type='date' id='end1_date' name='end1_date' min='1970-01-01' max='2020-12-09'>";
        html = html + "</label>";
        html = html + "</div>";

        html = html + "<div class='form-group'>";
        html = html + "<label for='start2_date'>Select the second start date (Dropdown) </label>";
        html = html + "<input type='date' id='start2_date' name='start2_date' min='1970-01-01' max='2020-12-09'>";
        html = html + "</label>";
        html = html + "</div>";

        html = html + "<div class='form-group'>";
        html = html + "<label for='end2_date'>Select the second end date (Dropdown) </label>";
        html = html + "<input type='date' id='end2_date' name='end2_date' min='1970-01-01' max='2020-12-09'>";
        html = html + "</label>";
        html = html + "</div>";

        html = html + "</br><button type='submit'>Submit</button>";

        html = html + "</form>";

        html = html + "</div>";

        html = html +"<div style='display:flex; flex-direction:column; flex-grow:8;'>";

        //Get the Form Data
        String metric_drop = context.formParam("metric_drop");
        String station_drop = context.formParam("station_drop");
        String numWS_textbox = context.formParam("numWS_textbox");
        String start1_date = context.formParam("start1_date");
        String end1_date = context.formParam("end1_date");
        String start2_date = context.formParam("start2_date");
        String end2_date = context.formParam("end2_date");

        if (metric_drop == null || station_drop == null || numWS_textbox == null || numWS_textbox == "" || start1_date == null || end1_date == null || start2_date == null ||
        end2_date == null) {
            // If NULL, nothing to show, therefore we make some "no results" HTML
            html = html + "<h2><i>No Results to shown for table 1</i></h2>";
        } else {
            // If NOT NULL, then lookup the movie by type!
            html = html + "<h3>Table 1</h3>";
            html = html + "<table>";
            html = html + "<th>Weather Station</th>";
            html = html + "<th>Average1</th>";
            html = html + "<th>Average2</th>";
            html = html + "<th>%Change</th>";
            html = html + "<th>Difference</th>";
            html = html + getWS3HTML(metric_drop, start1_date, end1_date, start2_date, end2_date, numWS_textbox);
            html = html + "</table>";
        }

        html = html +"</div>";

        // Close Content div
        html = html + "</div>";

        // Footer
        html = html + """
            <div class='footer'>
                <p>COSC2803 - Studio Project Starter Code (ACC-Apr2025)</p>
            </div>
        """;

        // Finish the HTML webpage
        html = html + "</body>" + "</html>";
        

        // DO NOT MODIFY THIS
        // Makes Javalin render the webpage
        context.html(html);
    }

    public String getWS3HTML(String metric, String start1, String end1, String start2, String end2, String numWS) {

        // Create the ArrayList to return - of Strings for the movie titles
        String html = "";

        // Setup the variable for the JDBC connection
        Connection connection = null;

        try {
            // Connect to JDBC database
            connection = DriverManager.getConnection(JDBCConnection.DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            // The Query
            String query = "WITH Avg AS (SELECT l.name, ws.stationid,AVG(CASE WHEN ws.date BETWEEN '"+ start1 + "' AND '" 
                            + end1 +"' THEN ws." + metric + " ELSE NULL END) AS avg1, AVG(CASE WHEN ws.date BETWEEN '"+ start2 + "' AND '"
                            + end2 + "' THEN ws." + metric + """
                             ELSE NULL END) AS avg2 
                            FROM weatherstation ws 
                            JOIN location l ON l.site=ws.stationid 
                            GROUP BY l.name, ws.stationid),
                            ChangeRate AS (
                                SELECT name,stationid, (((avg1 - avg2)/avg1)*100) AS change
                                FROM Avg
                                GROUP BY name, stationid),
                            Row1 AS (
                                SELECT stationid, change
                                FROM ChangeRate
                                LIMIT 1),
                            Difference AS (
                                SELECT cr.stationid,(cr.change - r.change) AS diff
                                FROM ChangeRate cr
                                CROSS JOIN Row1 r)
                            SELECT a.name AS ws, a.avg1, a.avg2, cr.change, d.diff AS difference
                            FROM Avg a
                            JOIN ChangeRate cr ON a.name = cr.name AND a.stationid = cr.stationid
                            JOIN Difference d ON d.stationid = a.stationid AND a.stationid = d.stationid
                            LIMIT""" + " " + numWS;

            // Get Result
            ResultSet results = statement.executeQuery(query);
            System.out.println(results);

            while (results.next()) {
                String ws = results.getString("ws");
                String avg1 = results.getString("avg1");
                String avg2 = results.getString("avg2");
                String change = results.getString("change");
                String difference = results.getString("difference");

                html = html + "<tr>";
                html = html + "<td>" + ws + "</td>";
                html = html + "<td>" + avg1 + "</td>";
                html = html + "<td>" + avg2 + "</td>";
                html = html + "<td>" + change + "</td>";
                html = html + "<td>" + difference + "</td>";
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

        // Finally we return all of the movie titles
        return html;
    }

}
