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
        String html = "<html>";

        // Add some Head information
        html = html + "<head>" + 
               "<title>Subtask 2.2</title>";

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
                <h1>Subtask 2.B</h1>
            </div>
        """;

        // Add Div for page Content
        html = html + "<div class='content'>";

        // LEFT SIDE
        html = html + "<div style='display: flex; height: 100vh;'>";
        html = html + "<div style= 'width: 40%; background-color: #e0f7fa; padding: 20px;'>";
        html = html + "<h2>Filter & Sort</h2>";
        //buttons etc. go here:
        html = html + "<form action='/page2B.html' method='get'>";
        //html = html + "<div style='background-color: #b3d9ff; padding: 20px; width: 45%; float: left;'>";

        JDBCConnection jdbc = new JDBCConnection();
        html = html + jdbc.getClimateMetricsHTML();

        html = html + "<label>From Station ID:</label><br>";
        html = html + jdbc.getAllStationIDsHTML("startStation");

        html = html + "<br><br><label>To Station ID:</label><br>";
        html = html + jdbc.getAllStationIDsHTML("endStation");

        //  html = html + "<br><br><label>Start Date:</label><br>";
        //  html = html + jdbc.getAllDatesHTML("startDate");

        // html = html + "<br><br><label>End Date:</label><br>";
        // html = html + jdbc.getAllDatesHTML("endDate");

        // html = html + "<br><br><button type='submit'>Go</button>";

        html = html + "</div>";
        html = html + "</form";





        
        
        html = html + "</div>";

        //RIGHT SIDE
        html = html + "<div style='width: 60%; padding: 20px;'>";
        html = html + "<h2>Data Display</h2>";



        html = html + "</div>";



        
        
        
            // STOP HERE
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

}
