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
public class PageST3B implements Handler {

    // URL of this page relative to http://localhost:7001/
    public static final String URL = "/page3B.html";

    @Override
    public void handle(Context context) throws Exception {
        // Create a simple HTML webpage in a String
          String html = "<!DOCTYPE html>";

          html = html + "<html>";

        // Add some Head information
        html = html + "<head>" + 
               "<title>Subtask 3.2</title>";

        // Add some CSS (external file)
        html = html + "<link rel='stylesheet' type='text/css' href='common.css' />";
        html = html + "</head>";
        html = html + "<meta charset=\"utf-8\">";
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
                <h1>Similar Metrics (Subtask 3B)</h1>
            </div>
        """;

        // Add Div for page Content
        html = html + "<div class='content'>";

        //START OF LEFT (FILTER)
        html = html + "<div style='display: flex; height: 100vh;'>";
        html = html + "<div style= 'width: 40%; background-color: #e0f7fa; padding: 20px; position: relative; text-align: left; display: flex; flex-direction: column; align-items: flex-start;'>";
        html = html + "<div style='width: 100%; text-align: center;'><h2>Filter & Sort</h2></div>";
        //buttons etc. go here:
        html = html + "<form action='/page3B.html' method='get'>";
        html = html + "<button type='reset' style='position: absolute; top: 10px; right: 10px; font-size: 20px' '>Reset</button>";

        //select dates
        html = html + "<strong>Select date range 1:</strong><br>";
        html = html + "<label>Start Date:</label><br>";
        html = html + "<input type='date' name='startDate1' required><br><br>";
        html = html + "<label>End date:</label><br>";
        html = html + "<input type='date' name='endDate1' required<br><br>";

        html = html + "<strong><br>Select date range 2:</strong><br>";
        html = html + "<label>Start Date:</label><br>";
        html = html + "<input type='date' name='startDate2' required><br><br>";
        html = html + "<label>End date:</label><br>";
        html = html + "<input type='date' name='endDate2' required<br><br>";

        //group-by which
        // html = html + "<br><strong>Group by:</strong><br>";
        // html = html + "<input type='radio' name='groupBy' value='year' required> Year<br>";
        // html = html + "<input type='radio' name='groupBy' value='quarter' required> Quarter<br>";
        // html = html + "<input type='radio' name='groupBy' value='halfDecade' required> Half Decade<br>";

        //reference metrics
        html = html + "<br><strong>Choose a reference metric:</strong><br>";
        html= html + "<input type='radio' name='referenceMetric' value='precipitation' required> Precipitation<br>";
        html= html + "<input type='radio' name='referenceMetric' value='evaporation' required> Evaporation<br>";
        html= html + "<input type='radio' name='referenceMetric' value='maxTemp' required> Max Tempn<br>";
        html= html + "<input type='radio' name='referenceMetric' value='minTemp' required> Min Temp<br>";
        html= html + "<input type='radio' name='referenceMetric' value='humidity' required> Humidity<br>";
        html= html + "<input type='radio' name='referenceMetric' value='sunshine' required> Sunshine<br>";
        html= html + "<input type='radio' name='referenceMetric' value='cloudAmount' required> Cloud Amount<br>";

        //checkboxes
        html = html + "<br><strong>Compare with metrics:</strong<br>";
        html = html + "<br><input type='checkbox' name='compareMetrics' value='precipitation'> Precipitation<br>";
        html = html + "<input type='checkbox' name='compareMetrics' value='evaporation'> Evaporation<br>";
        html = html + "<input type='checkbox' name='compareMetrics' value='maxTemp'> Max Temp<br>";
        html = html + "<input type='checkbox' name='compareMetrics' value='minTemp'> Min Temp<br>";
        html = html + "<input type='checkbox' name='compareMetrics' value='humidity'> Humidity<br>";
        html = html + "<input type='checkbox' name='compareMetrics' value='sunshine'> Sunshine<br>";
        html = html + "<input type='checkbox' name='compareMetrics' value='cloudAmount'> Cloud Amount<br>";

        html = html + "<br><br><button type='submit' style='font-size: 30px'>GO!</button>";

        html = html + "<p style='font-weight: normal; font-style: italic;'>This page can show you the way certain metrics such as rainfall, max temp, etc. from one date range behave compared to other metrics from a different date range. It will also calculate the percent change between metrics.</p>";
        

        //html = "</form>";

        //END OF LEFT (FILTER)
        html = html + "</div>";

        

        // RIGHT SIDE BEGINS
        html = html + "<div style='width: 60%; padding: 20px; max-height: 80vh; overflow-y: auto;'>";
        html = html + "<h2>Data Display</h2>";

        String startDate1 = context.queryParam("startDate1");
        String endDate1 = context.queryParam("endDate1");
        String startDate2 = context.queryParam("startDate2");
        String endDate2 = context.queryParam("endDate2");
        String referenceMetric = context.queryParam("referenceMetric");
        String[] compareMetrics = context.queryParams("compareMetrics").toArray(new String[0]);

        JDBCConnection jdbc = new JDBCConnection();
        String tableHTML = jdbc.getClimateComparison(startDate1, endDate1, startDate2, endDate2, referenceMetric, compareMetrics);

        html = html + tableHTML;


        
    
        
        //RIGHT SIDE ENDS
        html = html + "</div>";
        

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
