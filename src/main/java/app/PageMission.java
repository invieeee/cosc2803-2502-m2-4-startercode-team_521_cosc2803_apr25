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
 public class PageMission implements Handler {

     //URL of this page relative to http://localhost:7001/
     public static final String URL = "/mission.html";

     @Override
     public void handle(Context context) throws Exception {
          // Create a simple HTML webpage in a String
          String html = "<!DOCTYPE html>";

          html = html + "<html>";

         // Add some Head information
         html = html + "<head>" + 
                "<title>Our Mission</title>"; 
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

        // // Add header content block
         html = html + """
             <div class='header'>
                 <h1>Our Mission</h1>
             </div>
         """;

        // // Add Div for page Content
         html = html + "<div class='content'>";

        // // Add HTML for the page content
         //html = html + """
            // <p>Mission page content</p>
            // """;


          // This example uses JDBC to lookup the measurement flags
          //JDBCConnection jdbc = new JDBCConnection();

          //html = html + "<div class=>Content goes here</div>";

          html = html + "<div style='display: flex; justify-content: space-around; margin-top: 20px;'>";
          html = html +     "<div style='width: 45%; padding: 20px; border: 2px solid #4CAF50; border-radius: 10px; background-color: #f0f9f0;'>";
          html = html +         "<h2>Our Mission</h2>";
          html = html +         "<p>The main purpose of this data-driven website is to help you understand and analyse weather data from 1970 through 2020, collected by the Australian Bureau of Meteorology (BoM). The analysis of this data may aid you in understanding the impacts of man-made climate change.</p>";
          html = html +         "<p>Our website addresses man-made climate change by providing users with easy access to credible data sourced by the BoM, detailing the impacts across the country. Our website enables users to manipulate data as they wish, by selecting specific station ID&#39;s and time ranges and/or climate metrics. This removes the abstraction of climate change as an idea, and shows the user the long term effects that have been imposed on Australia in a visible and tangible way.</p>";
          html = html +         "<p>By visually showing and representing the effects of climate change on Australia in a simple and easy-to-digest manner, our site encourages users to learn about this data in hopes of eventually considering how their choices can be changed to minimise the negative impact.</p>";
          html = html + "</div>";

          html = html + "<div style='width: 45%; padding: 20px; border: 2px solid #2196F3; border-radius: 10px; background-color: #f0f4ff;'>";
          html = html +     "<h2>How to Use</h2>";
          html = html +         "<p>There are 9 pages to this website (located above on the navigation dock) that will explore different ways to manipulate and express climate data.</p>";
          html = html +          "<p>The key tasks you should be familiar with are:</p>";
          html = html +          "<ul>";
          html = html +             "<li>Selecting a station ID: Start typing in the box, a drop down menu will appear. You&#39;ll only be able to select valid station ID&#39;s that exist from our database to avoid errors.</li>";
          html = html +             "<li>Choose your date range: Pick a start and end date within 1970-2020. This refers to the time period you want to view data for.</li>";
          html = html +             "<li>Click the &lsquo;Go&rsquo; button: Once all necessary data has been selected, click &lsquo;Go&rsquo; to load the results. A loading spinner will appear while your data is being retrieved.</li>";
          html = html +             "<li>Reset button: A reset button is located at the top right of the data selection rectangle, clicking this will wipe all your selected data allowing you to re-enter new values.</li>";
          html = html +             "<li>Navigation dock: Use the navigation dock on the header to switch between the 9 pages. The page you are on will be underlined and greyed out to avoid confusion.</li>";
          html = html +          "</ul>";
          html = html +     "</div>";
          html = html + "</div>";

          JDBCConnection jdbc = new JDBCConnection();
          html = html + "<div style='display: flex; justify-content: space-between; gap: 20px; margin-top: 40px;'>";
          html = html + jdbc.getPersonaHTML("Barty Green", "bartyGreen.png"); 
          html = html + jdbc.getPersonaHTML("Bella Lee", "bellaLee.png");
          html = html + jdbc.getPersonaHTML("Cindy Silva", "cindySilva.png");
          html = html + "</div>";

          html = html + "<div style='display: flex; justify-content: space-between; margin-top: 40px;'>";
          html = html + jdbc.getStudentsHTML("A");
          html = html + jdbc.getStudentsHTML("B");
          html = html + jdbc.getStudentsHTML("C");

          html = html + "</div>";

          // Finish the List HTML - stop modifying from here
          html = html + "</ul>";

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
