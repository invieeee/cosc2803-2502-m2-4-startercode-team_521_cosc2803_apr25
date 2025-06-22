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
public class PageEquip implements Handler {

    // URL of this page relative to http://localhost:7001/
    public static final String URL = "/equipment.html";

    @Override
    public void handle(Context context) throws Exception {
        //JDBC Connection
        JDBCConnection jdbc = new JDBCConnection();

        // Create a simple HTML webpage in a String
          String html = "<!DOCTYPE html>";

          html = html + "<html>";

        // Add some Head information
        html = html + "<head>" + 
               "<title>Climate Equipment</title>";
        html = html + "<meta charset=\"utf-8\">";
        // Add some CSS (external file)
        html = html + """
                "<link rel='stylesheet' type='text/css' href='common.css' />";

                """;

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
                <h1>Climate Equipment</h1>
            </div>
        """;

        // Add Div for page Content
        html = html + "<div class='content'>";

        /*------------------------Global information - eye catching ---------------------- */
        int totalData = jdbc.getTotalDataCont(); 
        int totalStations = jdbc.getTotalWeatherStations();
        int totalYears = jdbc.getTotalYearSpan();

        html = html + "<div class=mainCards>";
            html = html + "<div class='mainSubCard'>"; 
            html = html + "<h1>" + totalData + "M</h1>";
            html = html + "<p>individual datapoints";
            html = html + "</div>";

            html = html + "<div class='mainSubCard'>"; 
            html = html + "<h1>" + totalStations + "</h1>";
            html = html + "<p>different weather stations across Australia";
            html = html + "</div>";

            html = html + "<div class='mainSubCard'>"; 
            html = html + "<h1>" + totalYears + "</h1>";
            html = html + "<p>years of data";
            html = html + "</div>";
        html = html + "</div>";

        // Next we will ask this *class* for the FLAGs
        ArrayList<FLAG> flagNames = jdbc.getFlags();


        
        // Add HTML for the FLAGs list
        html = html + "<h1>All quality measurement flags in the climate database</h1>";

        // Finally we can print out all of the quality flags
        html = html + """
            <table border=1>
                <tr>
                    <th> Data Type </th> 
                    <th> Description </th>
                </tr>
            """;

        for (FLAG name : flagNames) {
            html = html + "<tr>";
            html = html + "<td>" + name.getFlag() + "</td>";
            html = html + "<td>" + name.getDescription() + "</td>";
            html = html + "</tr>";
        }

        // Finish the List HTML
        html = html + "</table>";

        html = html + "<h1 style='margin-top: 20px;'>All datasets in the climate database</h1>";
        html = html + """
            <table border=1;>
                <tr>
                    <th> Data Type </th> 
                    <th> Description </th>
                </tr>
            """;
        ArrayList<description> data = jdbc.getDescriptions();

        // Finally we can print out all of the quality descriptions
        for (description name : data) {
            html = html + "<tr>";
            html = html + "<td>" + name.getTitle() + "</td>";
            html = html + "<td>" + name.getDescription() + "</td>";
            html = html + "</tr>";
        }

        // Finish the List HTML
        html = html + "</table>";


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
        //C:\Users\jainp\OneDrive\Desktop\2025\Semester1\studioMilestone\cosc2803-2502-m2-4-startercode-team_521_cosc2803_apr25\cosc2803-2502-apr25-studio-project\cosc2803-2502-apr25-studio-project\src\main\java\app\PageEquip.java
        context.html(html);
    }

}
