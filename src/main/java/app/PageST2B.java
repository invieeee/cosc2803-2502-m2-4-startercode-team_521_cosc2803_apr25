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
public class PageST2B implements Handler {

    // URL of this page relative to http://localhost:7001/
    public static final String URL = "/page2B.html";

    @Override
    public void handle(Context context) throws Exception {
        // Create a simple HTML webpage in a String
          String html = "<!DOCTYPE html>";

          html = html + "<html>";

        // Add some Head information
        html = html + "<head>" + 
               "<title>Subtask 2.2</title>";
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
                <h1>Climate Metrics (subtask 2B)</h1>
            </div>
        """;

        // Add Div for page Content
        html = html + "<div class='content'>";

        // LEFT SIDE
        html = html + "<div style='display: flex; height: 100vh;'>";
        html = html + "<div style= 'width: 40%; background-color: #e0f7fa; padding: 20px; position: relative;'>";
        html = html + "<h2>Filter & Sort</h2>";
        //buttons etc. go here:
        html = html + "<form action='/page2B.html' method='get'>";
        html = html + "<button type='reset' style='position: absolute; top: 10px; right: 10px; font-size: 20px'; '>Reset</button>";
        

        JDBCConnection jdbc = new JDBCConnection();
        html = html + jdbc.getClimateMetricsHTML();

        html = html + "<div style='margin-bottom: 10px; text-align: left;'>";
        html = html + "<div style='margin: 15px 0;'><strong>Select a range of station IDs:</strong></div>";
        html = html + "</div>";

        html = html + "<div style='display: flex; justify-content: flex-start; gap: 5px; margin-left: 10px; margin-bottom: 20px;'>";
        
        html = html + jdbc.getAllStationIDsHTML("startStation");

        html = html + jdbc.getAllStationIDsHTML("endStation");
        html = html + "</div>";

       //html = html + "<button>Add another range +</button>";

        
       html = html + "<div style='display: flex; gap: 60px; margin-top: 50px; text-align: left;'>";
       //html = html + "<div style='margin: 15px 0;'><strong>Select start date and end date:</strong></div>";
       html = html + "<div>";
       html = html + "<label for='startDate'><strong>Select start date:</strong></label><br>";
       html = html + "<input type='date' id='startDate' name='startDate' min='1970-01-01' max='2020-12-09' required><br><br>";
       html = html + "</div>";

       html = html + "<div>";
       html = html + "<label for='endDate'><strong>Select end date:</strong></label><br>";
       html = html + "<input type='date' id='endDate' name='endDate' min='1970-01-01' max='2020-12-09'required><br><br>";
       html = html + "</div>";

       html = html + "<label><input type='checkbox' id='summarise' name='summarise' value='true' style='font-size: 25px'> Summarise by State</label><br><br>";
       



       html = html + "</div>";


        

        html = html + "<br><br><button type='submit' style='font-size: 30px'>GO!</button>";
        html = html + "<p><i>This page can show you the way certain metrics such as rainfall, max temp, etc. have changed over the years due to climate change. Simply follow the instructions and select the necessary items, after which a table will appear on the right.</i></p>";



        html = html + "</div>";
        html = html + "</form";


        html = html + "</div>";

        //RIGHT SIDE
        html = html + "<div style='width: 60%; padding: 20px; max-height: 80vh; overflow-y: auto;'>";
        html = html + "<h2>Data Display</h2>";

        
        String metric = context.queryParam("metric");
        String startStation = context.queryParam("startStation");
        String endStation = context.queryParam("endStation");
        String startDate = context.queryParam("startDate");
        String endDate = context.queryParam("endDate");
        String summarise = context.queryParam("summarise");
        boolean isSummary = summarise != null && summarise.equals("true");

        if (metric == null || startStation == null || endStation == null || startDate == null || endDate == null) {
            html = html + "<h2><i>Missing some filter values. Please check your form inputs.</i></h2>";
        }

        else if (isSummary) {
            ArrayList<String> newResults = jdbc.getSummaryByState(metric, startStation, endStation, startDate, endDate);
            html = html + "<h2>Summary by State</h2><table border='1'><tr><th>State</th><th>total_metric " + metric + "</th></tr>";

            for (String row : newResults) {
                String[] parts = row.split(" \\| ");
                html = html + "<tr>";
                for (String part : parts) {
                    String[] labelValue = part.split(": ");
                    html = html + "<td>" + labelValue[1] + "</td>";
                }
                html = html + "</tr>";
            }
            html = html + "</table>";
        }

        else {
            ArrayList<String> results = jdbc.getFilteredData(metric, startStation, endStation, startDate, endDate);

            if (results.isEmpty()) {
                html = html + "<h2><i>No Results Found</i></h2>";
            }

            else {
                html = html + "<h2>Filtered Data</h2><table border='1'><tr><th>Station ID</th><th>Date</th><th>" + metric + "</th></tr>";
                for (String row : results) {
                    String[] parts = row.split(" \\| ");
                    html = html + "<tr>";
                    for (String part : parts) {
                        String[] labelValue = part.split(": ");
                        html = html + "<td>" + labelValue[1] + "</td>";

                    }
                    html = html + "</tr>";
                }
                html = html + "</table>";
            }
        }



        html = html + "</div>";

        html = html + "<div style='font-size: 0.8em; color: #666; margin-top: 5px; text-align: center;'>Scroll to see more (on the table)</div>";




        
        
        //html = html + "</form";
            // STOP HERE
        html = html + "</div>";
        

        

        // Footer
        html = html + """
            <div class='footer'>
                <h2>What would you like to see next...</h2>
                <div style='display:flex; flex-direction: row; gap: 20px;'>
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

}
