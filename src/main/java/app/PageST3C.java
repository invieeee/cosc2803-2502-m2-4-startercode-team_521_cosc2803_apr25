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
public class PageST3C implements Handler {

    // URL of this page relative to http://localhost:7001/
    public static final String URL = "/page3C.html";

    @Override
    public void handle(Context context) throws Exception {
        JDBCConnection jdbc = new JDBCConnection(); 
        // Create a simple HTML webpage in a String
          String html = "<!DOCTYPE html>";

          html = html + "<html>";

        // Add some Head information
        html = html + "<head>" + 
               "<title>Subtask 3.3</title>";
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
                <h1>Similarities in Climate Metrics</h1>
                <h4> This tool helps you uncover how different climate metrics relate to one another over time at a single 
                weather station. By selecting a station, defining a time period, and choosing a reference metric (such as cloud cover), 
                you can identify which other metrics have historically changed in similar ways. The system calculates the percentage 
                changes and uses these trends to highlight correlated metrics—helping you explore potential causal relationships between climate variables.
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

                            ArrayList<Integer> years = jdbc.getYears(); 
                            for (Integer temp : years) { 
                                html = html + "<option>" + temp + "</option>";
                            }

                            html = html + "</select>";
                        html = html + "</div>";

                        html = html + "<div style='margin-bottom: 10px; text-align: left;'>";
                            html = html + "<label for='Increment'><strong>Select:</strong></label><br>";
                            html = html + "<input type='radio' id='1' name='increment' value='1'>";
                            html = html + "<label for='1'>Year</label><br>";

                            html = html + "<input type='radio' id='5' name='increment' value='5'>";
                            html = html + "<label for='5'>Half Decade</label><br>";

                            html = html + "<input type='radio' id='10' name='increment' value='10'>";
                            html = html + "<label for='10'>Decade</label><br>";

                        html = html + "</div>";



        html = html + "<button type='reset' style='position: absolute; top: 10px; right: 10px; '>Reset</button>";


        html = html + "<div style='display: flex; justify-content: flex-start; gap: 5px; margin-left: 10px; margin-bottom: 20px;'>";
        
        html = html + "<div style='margin-bottom: 10px; text-align: left;'>";
        html = html + "<label><strong>Select one climate metric:</strong></label><br>";

        html = html + "<input type='radio' id='Precipitation' name='metric' value='Precipitation'>";
        html = html + "<label for='Precipitation'>Precipitation</label><br>";

        html = html + "<input type='radio' id='Evaporation' name='metric' value='Evaporation'>";
        html = html + "<label for=Evaporation'>Evaporation</label><br>";

        html = html + "<input type='radio' id='MaxTemp' name='metric' value='MaxTemp'>";
        html = html + "<label for='MaxTemp'>Max Temp</label><br>";

        html = html + "<input type='radio' id='MinTemp' name='metric' value='MinTemp'>";
        html = html + "<label for='MinTemp'>Min Temp</label><br>";

        html = html + "<input type='radio' id='Humidity' name='metric' value='Humidity'>";
        html = html + "<label for='Humidity'>Humidity</label><br>";

        html = html + "<input type='radio' id='Sunshine' name='metric' value='Sunshine'>";
        html = html + "<label for='Sunshine'>Sunshine</label><br>";

        html = html + "<input type='radio' id='CloudAmount' name='metric' value='CloudAmount'>";
        html = html + "<label for='CloudAmount'>Cloud Amount</label><br>";

        html = html + "</div>";
        html = html + "</div>";
        
        html = html + "<div style='display: flex; gap: 60px; margin-top: 50px; text-align: left;'>";
        html = html + "<label for='station'><strong>Select Weather Station Location:</strong></label><br>";
        html = html + "<select type='station_drop' id='station' name='station' required><br><br>";

        ArrayList<String> locations = jdbc.getLocationNames();
        for (String temp : locations) { 
            html = html + "<option>" + temp.toLowerCase() + "</option>";
        }

        html = html + "</select>";
        html = html + "</div>";

       html = html + "<div style='display: flex; gap: 60px; margin-top: 50px; text-align: left;'>";
       //html = html + "<div style='margin: 15px 0;'><strong>Select start date and end date:</strong></div>";
  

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
            ArrayList<ArrayList<String>> results = jdbc.getMetricImpact(startDate, increment, station, metric);

            if (results.isEmpty()) {
                html = html + "<h2><i>No Results Found</i></h2>";
                System.out.println(results);
            }

            else {
                Integer startDateInt = Integer.valueOf(startDate); 
                Integer incrementInt = Integer.valueOf(increment); 

                html = html + "<h2>Results</h2>";
                html = html + "<h5> " + results.size() + " results found </h5>";
                html = html + "<table border-collapse: collapse; border='1'><tr>";
                html = html + "<th>Metric</th>";
                html = html + "<th>Total (" + startDateInt + " - " + (startDateInt + incrementInt) + ")</th>";
                html = html + "<th>Total (" + (startDateInt + incrementInt) + " - " + (startDateInt + incrementInt + incrementInt) + ")</th>";
                html = html + "<th>Change</th><th>CompareChange</th></tr>";
                for (ArrayList<String> row : results) {
                    
                    html = html + "<tr>";
                    for (int i = 0; i < row.size(); i++) {
                        html = html + "<td>" + row.get(i); 
                        if( i == 1 || i == 2) { 
                            if (row.get(0).equals("Precipitation")) { 
                                html = html + "mm </td>";
                            }
                            else if (row.get(0).equals("Evaporation")) {
                                html = html + "mm </td>"; 
                            }
                            else if (row.get(0).equals("MaxTemp")) { 
                                html = html + "C </td>";
                            }
                            else if (row.get(0).equals("MinTemp")) { 
                                html = html + "C </td>";
                            }
                            else if (row.get(0).equals("Humidity")) {
                                html = html + "% </td>";
                            }
                            else if(row.get(0).equals("Sunshine")) { 
                                html = html + "hours </td>";
                            }
                            else if (row.get(0).equals("CloudAmount")) {
                                html = html + "oktas </td>";
                            }
                        }
                        else if(i == 3) { 
                            html = html + "% </td>";
                        }

                        else { 
                            html = html + "</td>";
                        }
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

        // Finish the HTML webpage
        html = html + "</body>" + "</html>";
        

        // DO NOT MODIFY THIS
        // Makes Javalin render the webpage
        context.html(html);
    }

}
