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
               "<title>Subtask 3.1</title>";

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
                <a href='page2A.html'>Sub Task 2.A</a>
                <a href='page2B.html'>Sub Task 2.B</a>
                <a href='page2C.html'>Sub Task 2.C</a>
                <a href='page3A.html'>Sub Task 3.A</a>
                <a href='page3B.html'>Sub Task 3.B</a>
                <a href='page3C.html'>Sub Task 3.C</a>
            </div>
        """;

        // Add header content block
        html = html + """
            <div class='header'>
                <h1>Subtask 3.A</h1>
            </div>
        """;

        // Add Div for page Content
        html = html + "<div class='content'>";

        // Add HTML for the page content
        html = html + """
            <p>Use the box below to filter and sort for data: </p>
            """;
        
        //html for form
        html = html + "<form action='/page2A.html' method='post'>";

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
        html = html + "<label for='start1_date'>Select the first start date (Dropdown) </label>";
        html = html + "<input type='date' id='start1_date' min='1970-01-01' max='2020-12-09' required>";
        html = html + "</label>";
        html = html + "</div>";

        html = html + "<div class='form-group'>";
        html = html + "<label for='end1_date'>Select the first end date (Dropdown) </label>";
        html = html + "<input type='date' id='end1_date' min='1970-01-01' max='2020-12-09' required>";
        html = html + "</label>";
        html = html + "</div>";

        html = html + "<div class='form-group'>";
        html = html + "<label for='start2_date'>Select the second start date (Dropdown) </label>";
        html = html + "<input type='date' id='start2_date' min='1970-01-01' max='2020-12-09' required>";
        html = html + "</label>";
        html = html + "</div>";

        html = html + "<div class='form-group'>";
        html = html + "<label for='end2_date'>Select the second end date (Dropdown) </label>";
        html = html + "<input type='date' id='end2_date' min='1970-01-01' max='2020-12-09' required>";
        html = html + "</label>";
        html = html + "</div>";

        html = html + "   <button type='submit'>Submit</button>";

        html = html + "</form>";

        //Get the Form Data
        String metric_drop = context.formParam("metric_drop");
        String station_drop = context.formParam("station_drop");
        String start1_date = context.formParam("start1_date");
        String start2_date = context.formParam("start2_date");
        String end1_date = context.formParam("end1_date");
        String end2_date = context.formParam("end2_date");

        if (metric_drop == null || station_drop == null || start1_date == null || start2_date == null || end1_date == null ||
        end2_date == null) {
            // If NULL, nothing to show, therefore we make some "no results" HTML
            html = html + "<h2><i>No Results to shown for table 1</i></h2>";
        } else {
            // If NOT NULL, then lookup the movie by type!
            html = html + "<h3>Table 1</h3>";
            html = html + "<table>";
            html = html + "<th>Weather Station</th>";
            html = html + "<th>Average" + metric_drop + " from (" + start1_date + " to " + end1_date + ")</th>";
            html = html + "<th>Average" + metric_drop + " from (" + start2_date + " to " + end2_date + ")</th>";
            html = html + getWSCompare(metric_drop, station_drop, start1_date, start2_date, end1_date, end2_date);
            html = html + "</table>";
        }



        String metric_drop = context.formParam("metric_drop");
        String station_drop = context.formParam("station_drop");
        String start1_drop = context.formParam("start1_drop");
        String end1_drop = context.formParam("end1_drop");
        String start2_drop = context.formParam("start2_drop");
        String end2_drop = context.formParam("end2_drop");

        if (metric_drop == null || station_drop == null || start1_drop == null || end1_drop == null || start2_drop == null || end2_drop == null) {
            // If NULL, nothing to show, therefore we make some "no results" HTML
            html = html + "<h2><i>No Results to shown for table 1</i></h2>";
        } else {
            // If NOT NULL, then lookup the movie by type!
            html = html + "<h3>Table 1</h3>";
            html = html + "<table>";
            html = html + "<th>Weather Station</th>";
            html = html + "<th>Average for 1st Time Period</th>";
            html = html + "<th>Average for 2nd Time Period</th>";
            html = html + "<th>%Change</th>";
            html = html + "<th>Difference from chosen station</th>";
            html = html + getWS3HTML(metric_drop, station_drop, start1_drop, end1_drop, start2_drop, end2_drop);
            html = html + "</table>";
        }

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

    public String getWSCompare(String metric_drop, String station_drop, String start1_date, String start2_date, String end1_date, String end2_date) {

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
            String query = "SELECT site, name, region, lat FROM location WHERE trim(state) = '"
                            + state + "' AND (lat BETWEEN +" + latStart + " AND " + latEnd +") GROUP BY site ORDER BY " + T1 + " " + sort1 + ';';

            // Get Result
            ResultSet results = statement.executeQuery(query);
            System.out.println(results);

            while (results.next()) {
                String site = results.getString("site");
                String name = results.getString("name");
                String region = results.getString("region");
                String lat = results.getString("lat");

                html = html + "<tr>";
                html = html + "<td>" + site + "</td>";
                html = html + "<td>" + name + "</td>";
                html = html + "<td>" + region + "</td>";
                html = html + "<td>" + lat + "</td>";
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

    public String getWS3HTML(String metric, String station, String start1, String end1, String start2, String end2) {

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
            String query = "SELECT site, name, region, lat FROM location WHERE trim(state) = '"
                            + state + "' AND (lat BETWEEN +" + latStart + " AND " + latEnd +") GROUP BY site ORDER BY " + T1 + " " + sort1 + ';';

            // Get Result
            ResultSet results = statement.executeQuery(query);
            System.out.println(results);

            while (results.next()) {
                String ws = results.getString("site");
                String avg1 = results.getString("name");
                String avg2 = results.getString("region");
                String change = results.getString("lat");
                String difference = results.getString("lat");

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
