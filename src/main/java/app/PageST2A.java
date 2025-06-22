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
public class PageST2A implements Handler {

    // URL of this page relative to http://localhost:7001/
    public static final String URL = "/page2A.html";

    @Override
    public void handle(Context context) throws Exception {
        // Create a simple HTML webpage in a String
          String html = "<!DOCTYPE html>";

          html = html + "<html>";

        // Add some Head information
        html = html + "<head>" + 
               "<title>Weather Stations</title>";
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
                <h1>Climate By Weather Station</h1>
            </div>
        """;

        // Add Div for page Content
        html = html + "<div class='content'>";

        // Add HTML for the page content
        
        html = html + "<div style= 'display: flex;'>";
        html = html + "<div style= 'text-align: left; width: 35%; background-color: #e0f7fa; padding: 20px; margin: 10px 10px; position: relative; box-shadow:0 0 5px grey;'>";

        html = html + "<h2>Filter</h2>";
        
        html = html + "<form action='/page2A.html' method='post'>";

        html = html + "<button type='reset' style='position: absolute; top: 10px; right: 10px;'>Reset</button>";
        
        html = html + "   <div class='form-group'>";
        html = html + "      <label for='state_drop'>Select the state (Dropdown)</label>";
        html = html + "      <select id='state_drop' name='state_drop'>";

        JDBCConnection jdbc = new JDBCConnection();
        ArrayList<String> states = jdbc.getAllStates();

        for (String state: states) {
            html = html + "<option>" + state + "</option>";
        }

        html = html + "      </select>";
        html = html + "   </div>";

        html = html + "   <div class='form-group'>";
        html = html + "      <label for='latStart_textbox'>Select a start latitude (Textbox)</label>";
        html = html + "      <input class='form-control' id='latStart_textbox' name='latStart_textbox'>";
        html = html + "   </div>";

        html = html + "   <div class='form-group'>";
        html = html + "      <label for='latEnd_textbox'>Select an end latitude (Textbox)</label>";
        html = html + "      <input class='form-control' id='latEnd_textbox' name='latEnd_textbox'>";
        html = html + "   </div>";

        html = html + "   <div class='form-group'>";
        html = html + "      <label for='metric_drop'>Select the metric (Dropdown)</label>";
        html = html + "      <select id='metric_drop' name='metric_drop'>";

        html = html + jdbc.getMetrics();

        html = html + "      </select>";
        html = html + "   </div>";

        html = html + "<h2>Sort - Table 1</h2>";
        html = html + "   <div class='form-group'>";
        html = html + "      <label for='T1_drop'>Select a column to sort (Dropdown)</label>";
        html = html + "      <select id='T1_drop' name='T1_drop'>";

        html = html + jdbc.T1Columns();

        html = html + "      </select>";
        html = html + "   </div>";

        html = html + "   <div class='form-group'>";
        html = html + "      <label for='sort1_drop'>Sort the column by (Dropdown)</label>";
        html = html + "      <select id='sort1_drop' name='sort1_drop'>";

        html = html + "<option value='asc'>Ascending</option>";
        html = html + "<option value='desc'>Descending</option>";

        html = html + "      </select>";
        html = html + "   </div>";

        html = html + "<h2>Sort - Table 2</h2>";
        html = html + "   <div class='form-group'>";
        html = html + "      <label for='T2_drop'>Select a column to sort (Dropdown)</label>";
        html = html + "      <select id='T2_drop' name='T2_drop'>";

        html = html + jdbc.T2Columns();

        html = html + "      </select>";
        html = html + "   </div>";

        html = html + "   <div class='form-group'>";
        html = html + "      <label for='sort2_drop'>Sort the column by (Dropdown)</label>";
        html = html + "      <select id='sort2_drop' name='sort2_drop'>";

        html = html + "<option value='asc'>Ascending</option>";
        html = html + "<option value='desc'>Descending</option>";

        html = html + "      </select>";
        html = html + "   </div>";

        html = html + "   </br><button type='submit'>Submit</button>";

        html = html + "</form>";

        html = html + "</div>";

        html = html +"<div style='display:flex; flex-direction:column; flex-grow:8;'>";

        //Get the Form Data
        String state_drop = context.formParam("state_drop");
        String latStart_textbox = context.formParam("latStart_textbox");
        String latEnd_textbox = context.formParam("latEnd_textbox");
        String metric_drop = context.formParam("metric_drop");
        String T1_drop = context.formParam("T1_drop");
        String T2_drop = context.formParam("T2_drop");
        String sort1_drop = context.formParam("sort1_drop");
        String sort2_drop = context.formParam("sort2_drop");
        // String state_drop = context.queryParam("state_drop");
        if (state_drop == null || latStart_textbox == null || latStart_textbox == "" || latEnd_textbox == null || latEnd_textbox 
        == "") {
            // If NULL, nothing to show, therefore we make some "no results" HTML
            html = html + "<h2><i>No Results to shown for table 1</i></h2>";
        } else {
            // If NOT NULL, then lookup the movie by type!
            html = html + "<h3>Table 1</h3>";
            html = html + "<table border='1' style='border-collapse: collapse;'>";
            html = html + "<th>Site</th>";
            html = html + "<th>Name</th>";
            html = html + "<th>Region</th>";
            html = html + "<th>Latitude</th>";
            html = html + getWS1HTML(state_drop, latStart_textbox, latEnd_textbox, T1_drop, sort1_drop);
            html = html + "</table>";
        }

        if (state_drop == null || latStart_textbox == null || latStart_textbox == "" || latEnd_textbox == null || latEnd_textbox 
        == "" || metric_drop == null) {
            // If NULL, nothing to show, therefore we make some "no results" HTML
            html = html + "<h2><i>No Results to shown for table 2</i></h2>";
        } else {
            // If NOT NULL, then lookup the movie by type!
            html = html + "<h3>Table 2</h3>";
            html = html + "<table border='1' style='border-collapse: collapse;'>";
            html = html + "<th>Region</th>";
            html = html + "<th>No. Of Weather Stations</th>";
            html = html + "<th>" + metric_drop + "</th>";
            html = html + getWS2HTML(state_drop, latStart_textbox, latEnd_textbox, metric_drop, T2_drop, sort2_drop);
            html = html + "</table>";
        }

        html = html + "</div>"+"</div>";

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

     
    public String getWS1HTML(String state, String latStart, String latEnd, String T1, String sort1) {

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
                double lat = results.getDouble("lat");

                html = html + "<tr>";
                html = html + "<td>" + site + "</td>";
                html = html + "<td>" + name + "</td>";
                html = html + "<td>" + region + "</td>";
                html = html + "<td>" + String.format("%.2f", lat) + "</td>";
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

    public String getWS2HTML(String state, String latStart, String latEnd, String metric, String T2, String sort2) {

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
            String query ="";
            if (metric.equals("Humidity")){
            query = "SELECT l.region, COUNT(DISTINCT l.site) AS numWS, (AVG(Humid00 + Humid03 + Humid06 + Humid09 + Humid12 + Humid15 + Humid18 + Humid21)) AS AVGmetric FROM location l JOIN weatherstation ws ON l.site = ws.stationid WHERE l.state = '"
                    + state + "' and (l.lat BETWEEN "
                    + latStart + " AND " + latEnd + ") GROUP BY l.region ORDER BY " + T2 + " " + sort2 + ';';
            }
            else if (metric.equals("Cloud Amount")){
            query = "SELECT l.region, COUNT(DISTINCT l.site) AS numWS, (AVG(OKTA00 + OKTA03 + OKTA06 + OKTA09 + OKTA12 + OKTA15 + OKTA18 + OKTA21)) AS AVGmetric FROM location l JOIN weatherstation ws ON l.site = ws.stationid WHERE l.state = '"
                    + state + "' and (l.lat BETWEEN "
                    + latStart + " AND " + latEnd + ") GROUP BY l.region ORDER BY " + T2 + " " + sort2 + ';';
            }
            else{
            query = "SELECT l.region, COUNT(DISTINCT l.site) AS numWS, AVG(ws."
                    + metric + ") AS AVGmetric FROM location l JOIN weatherstation ws ON l.site = ws.stationid WHERE trim(state) = '"
                    + state + "' AND (l.lat BETWEEN" + latStart + " AND " + latEnd +") GROUP BY l.region ORDER BY " + T2 + " " + sort2 + ';';
            }

            // Get Result
            ResultSet results = statement.executeQuery(query);
            System.out.println(results);

            while (results.next()) {
                String region = results.getString("region");
                String numWS = results.getString("numWS");
                double AVGmetric = results.getDouble("AVGmetric");

                html = html + "<tr>";
                html = html + "<td>" + region + "</td>";
                html = html + "<td>" + numWS + "</td>";
                html = html + "<td>" + String.format("%.2f", AVGmetric) + "</td>";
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
