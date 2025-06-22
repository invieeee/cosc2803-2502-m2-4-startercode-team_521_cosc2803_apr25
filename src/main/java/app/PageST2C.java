package app;

import java.util.ArrayList;

import io.javalin.http.Context;
import io.javalin.http.Handler;

/**
 * Example Index HTML class using Javalin
 * <p>
 * Generate a static HTML page using Javalin
 * by writing the raw HTML into a Java String object
 *
 * @author Timothy Wiley, 2023. email: timothy.wiley@rmit.edu.au
 * @author Santha Sumanasekara, 2021. email: santha.sumanasekara@rmit.edu.au
 */
public class PageST2C implements Handler {

    // URL of this page relative to http://localhost:7001/
    public static final String URL = "/page2C.html";
    @Override
    public void handle(Context context) throws Exception {
        // Create a simple HTML webpage in a String
        JDBCConnection jdbc = new JDBCConnection(); 
          String html = "<!DOCTYPE html>";

          html = html + "<html>";

        // Add some Head information
        html = html + "<head>" + 
               "<title>Subtask 2.3</title>";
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
                <h1>Climate Data Quality (Subtask 2.C)</h1>
                <h4>This tool allows you to explore and analyze the quality of climate data collected from stations across all Australian states 
                and regions. You can select a specific quality flag, choose a climate metric (such as humidity or temperature), and define a date 
                range to filter the data. The results displays the station-level records, its value, and associated quality flag. You can also 
                generate summaries state, such as counting how often each quality flag appears over a given time period. This tool is designed 
                to help identify patterns, gaps, and potential issues in climate data quality over time.</h4>
            </div>
        """;

        // Add Div for page Content
        html = html + "<div class='content'>";

            html = html + "<div style='display: flex; height: 100vh;'>";
                html = html + "<div style= 'width: 40%; background-color: #e0f7fa; padding: 20px; position: relative;'>";
                    html = html + "<h2>Filter & Sort</h2>";

                    html = html + "<form action='/page2C.html' method='get'>";
                    html = html + "<button type='reset' style='position: absolute; top: 10px; right: 10px; '>Reset</button>";
    

                    ArrayList<FLAG> flags =  jdbc.getFlags();
                    html = html + "<div style='margin-bottom: 10px; text-align: left;'>";
                        html = html + "<label><strong>Select quality flag:</strong></label><br>";
                        for (FLAG curr : flags) { 
                            String currFlag = curr.getFlag(); 
                            
                            html = html + "<input type='radio' id='" + currFlag + "' name='flag' value='" + currFlag + "'>";
                            html = html + "<label for='" + currFlag + "'>" + currFlag + "</label><br>";
                        }
                    html = html + "</div>";

                    html = html + "<div style='margin-bottom: 10px; text-align: left;'>";
                        html = html + "<label><strong>Select one climate metric:</strong></label><br>";

                        html = html + "<input type='radio' id='precipitation' name='metric' value='precipitation'>";
                        html = html + "<label for='precipitation'>Precipitation</label><br>";

                        html = html + "<input type='radio' id='evaporation' name='metric' value='evaporation'>";
                        html = html + "<label for='evaporation'>Evaporation</label><br>";

                        html = html + "<input type='radio' id='maxtemp' name='metric' value='maxtemp'>";
                        html = html + "<label for='maxtemp'>Max Temp</label><br>";

                        html = html + "<input type='radio' id='mintemp' name='metric' value='mintemp'>";
                        html = html + "<label for='mintemp'>Min Temp</label><br>";

                        html = html + "<input type='radio' id='humidity' name='metric' value='humidity'>";
                        html = html + "<label for='humidity'>Humidity</label><br>";

                        html = html + "<input type='radio' id='sunshine' name='metric' value='sunshine'>";
                        html = html + "<label for='sunshine'>Sunshine</label><br>";

                        html = html + "<input type='radio' id='cloudamount' name='metric' value='cloudamount'>";
                        html = html + "<label for='cloudamount'>Cloud Amount</label><br>";

                    html = html + "</div>";
        
                    html = html + "<div style='display: flex; gap: 60px; margin-top: 50px; text-align: left;'>";
                    //html = html + "<div style='margin: 15px 0;'><strong>Select start date and end date:</strong></div>";
                        html = html + "<div>";
                            html = html + "<label for='startDate'><strong>Select start date:</strong></label><br>";
                            html = html + "<input type='date' id='startDate' name='startDate' min='1970-01-01' max='2020-12-09' required><br><br>";
                        html = html + "</div>";

                        html = html + "<div>";
                            html = html + "<label for='endDate'><strong>Select end date:</strong></label><br>";
                            html = html + "<input type='date' id='endDate' name='endDate' min='1970-01-01' max='2020-12-09'required><br><br>";

                            html = html + "<label><input type='checkbox' id='summarise' name='summarise' value='true'> Summarise by State</label><br><br>";
                        html = html + "</div>";      

                    html = html + "</div>";
        
                    html = html + "<br><br><button type='submit'>SUBMIT</button>";
                    html = html + "</form";
                html = html + "</div>";
            html = html + "</div>";

        html = html + "<div style='width: 60%; padding: 20px; max-height: 80vh; overflow-y: auto;'>";

        String flag = context.queryParam("flag");
        String metric = context.queryParam("metric");
        String startDate = context.queryParam("startDate");
        String endDate = context.queryParam("endDate");
        String summarise = context.queryParam("summarise");
        boolean summariseBool = Boolean.valueOf(summarise); 

        if (flag == null && metric == null && startDate == null && endDate == null) { 
            html = html + "<h2><i>Select inputs to begin</i></h2>";
        }
        else if (flag == null || metric == null || startDate == null || endDate == null) {
            if(flag == null) { 
                html = html + "<h2><i>Invalid or Null Flag selection</i></h2>";
            }
            else if(metric == null) { 
                html = html + "<h2><i>Invalid or Null climate metric selection</i></h2>";
            }
            else if (startDate == null) { 
                html = html + "<h2><i>Invalid or Null start date</i></h2>";
            }
            else if (endDate == null) { 
                html = html + "<h2><i>Invalid or null end date</i></h2>";
            }
        }

        else if (summariseBool) {
            ArrayList<ArrayList<String>> results = jdbc.getClimateDataByFLagSummary(flag, metric, startDate, endDate);
            
            if (results.isEmpty()) {
                html = html + "<h2><i>No Results Found</i></h2>";
                html = html + "<h5> " + results.size() + " results found </h5>";
            }

            else {
                html = html + "<h2>Results</h2>";
                html = html + "<h5> " + results.size() + " results found </h5>"; 
                html = html + "<table style=border-collapse: collapse; border='1'><tr><th>State</th><th>No. of Weather Stations</th></tr>";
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

        else {
            ArrayList<ArrayList<String>> results = jdbc.getClimateDataQualityByFlag(flag, metric, startDate, endDate);

            if (results.isEmpty()) {
                html = html + "<h2><i>No Results Found</i></h2>";
            }

            else {
                html = html + "<h2>Results</h2>";
                html = html + "<h5> " + results.size() + " results found </h5>";
                html = html + "<table border='1'><tr><th>Station ID</th><th>Date</th><th>" + metric + "</th></tr>";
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

        // //javascript for sorting table using w3Schools tutorial.
        // html = html + """
        //     <script>
        //         function sortTable() {
        //             var table, rows, switching, i, x, y, shouldSwitch;
        //             table = document.getElementById("myTable");
        //             switching = true;

        //             while (switching) {
        //                 switching = false;
        //                 rows = table.rows;
                        
        //                 for (i = 1; i < (rows.length - 1); i++) {
        //                 shouldSwitch = false;

        //                 x = rows[i].getElementsByTagName("TD")[0];
        //                 y = rows[i + 1].getElementsByTagName("TD")[0];

        //                     if (x.innerHTML.toLowerCase() > y.innerHTML.toLowerCase()) {
        //                         shouldSwitch = true;
        //                         break;
        //                     }
        //                 }

        //                 if (shouldSwitch) {
        //                 rows[i].parentNode.insertBefore(rows[i + 1], rows[i]);
        //                 switching = true;
        //                 }
        //             }
        //         }
        //         </script>

        //         """;
        // Finish the HTML webpage
        html = html + "</body>" + "</html>";
        

        // DO NOT MODIFY THIS
        // Makes Javalin render the webpage
        context.html(html);
    }

}
