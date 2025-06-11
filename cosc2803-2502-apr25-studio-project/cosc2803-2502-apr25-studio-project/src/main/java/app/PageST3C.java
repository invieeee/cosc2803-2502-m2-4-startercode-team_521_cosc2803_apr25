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
public class PageST3C implements Handler {

    // URL of this page relative to http://localhost:7001/
    public static final String URL = "/page3C.html";

    @Override
    public void handle(Context context) throws Exception {
        JDBCConnection jdbc = new JDBCConnection(); 
        // Create a simple HTML webpage in a String
        String html = "<html>";

        // Add some Head information
        html = html + "<head>" + 
               "<title>Subtask 3.3</title>";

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
                <h1>Subtask 3.C</h1>
            </div>
        """;

        // Add Div for page Content
        html = html + "<div class='content'>";

            html = html + "<div style='display: flex; height: 100vh;'>";
                html = html + "<div style= 'width: 40%; background-color: #e0f7fa; padding: 20px; position: relative;'>";
                    html = html + "<h2>Filter & Sort</h2>";

                    html = html + "<form action='/page3C.html' method='get'>";
                        html = html + "<div style='display: flex; gap: 60px; margin-top: 50px; text-align: left;'>";
                            html = html + "<label for='startDate'><strong>Select start Year:</strong></label><br>";
                            html = html + "<select type='date_drop' id='startDate' name='startDate' required><br><br>";
                                html = html + "<option> 2005 </option>";
                            html = html + "</select>";
                        html = html + "</div>";

                        html = html + "<div style='margin-bottom: 10px; text-align: left;'>";
                            html = html + "<label for='Increment'><strong>Select:</strong></label><br>";
                            html = html + "<input type='radio' id='year' name='increment' value='year'>";
                            html = html + "<label for='year'>Year</label><br>";

                            html = html + "<input type='radio' id='hlafDecade' name='increment' value='halfDecade'>";
                            html = html + "<label for='hlafDecade'>Half Decade</label><br>";

                            html = html + "<input type='radio' id='halfDecade' name='increment' value='decade'>";
                            html = html + "<label for='decade'>Decade</label><br>";

                        html = html + "</div>";



        html = html + "<button type='reset' style='position: absolute; top: 10px; right: 10px; '>Reset</button>";


        html = html + "<div style='display: flex; justify-content: flex-start; gap: 5px; margin-left: 10px; margin-bottom: 20px;'>";

        html = html + jdbc.getClimateMetricsHTML();


        html = html + "</div>";
        
        html = html + "<div style='display: flex; gap: 60px; margin-top: 50px; text-align: left;'>";
        html = html + "<label for='station'><strong>Select start Year:</strong></label><br>";
        html = html + "<select type='station_drop' id='station' name='station' required><br><br>";
        html = html + "<option> ESSENDON AIRPORT </option>";

        html = html + "</select>";
        html = html + "</div>";

       html = html + "<div style='display: flex; gap: 60px; margin-top: 50px; text-align: left;'>";
       //html = html + "<div style='margin: 15px 0;'><strong>Select start date and end date:</strong></div>";
       html = html + "<div>";
       html = html + "<label><input type='checkbox' id='summarise' name='summarise' value='true'> Summarise by State</label><br><br>";
       html = html + "<label for='endDate'><strong>Select end date:</strong></label><br>";
       html = html + "</div>";      

       html = html + "</div>";
        html = html + "<br><br><button type='submit'>GO!</button>";

        html = html + "</div>";
        html = html + "</form";

        html = html + "</div>";

        html = html + "<div style='width: 60%; padding: 20px; max-height: 80vh; overflow-y: auto;'>";

        String increment = context.queryParam("increment");
        String metric = context.queryParam("metric");
        String startDate = context.queryParam("startDate");
        String station = context.queryParam("station");

        if (increment == null && metric == null && startDate == null && station == null) { 
            html = html + "<h2><i>Select inputs to begin</i></h2>";
        }
        else if (increment == null || metric == null || startDate == null || station == null) {
            if(increment == null) { 
                html = html + "<h2><i>Invalid or Null increment selection</i></h2>";
            }
            else if(metric == null) { 
                html = html + "<h2><i>Invalid or Null climate metric selection</i></h2>";
            }
            else if (startDate == null) { 
                html = html + "<h2><i>Invalid or Null start date</i></h2>";
            }
            else if (station == null) { 
                html = html + "<h2><i>Invalid or Null station</i></h2>";
            }
        }

        else {
            ArrayList<ArrayList<String>> results = jdbc.getMetricImpact(startDate, increment, station);

            if (results.isEmpty()) {
                html = html + "<h2><i>No Results Found</i></h2>";
            }

            else {
                html = html + "<h2>Results</h2><table border='1'><tr><th>Metric</th><th>Value1</th><th>Value3</th><th>Change</th></tr>";
                for (ArrayList<String> row : results) {
                    
                    html = html + "<tr>";
                    for (String val : row) {
                        html = html + "<td>" + val + "</td>";
                    }
                    html = html + "</tr>";
                }
                html = html + "</table>";
            }
        }



        html = html + "</div>";
        

        // Close Content div
        html = html + "</div>";

        // Footer
        html = html + """
            <div class='footer'>
                <p>COSC2803 - Studio Project Starter Code (ACC Apr2025)</p>
            </div>
        """;

        // Finish the HTML webpage
        html = html + "</body>" + "</html>";
        

        // DO NOT MODIFY THIS
        // Makes Javalin render the webpage
        context.html(html);
    }

}
