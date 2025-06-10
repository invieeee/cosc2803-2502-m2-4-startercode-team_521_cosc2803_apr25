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

        ArrayList<String> stationID = jdbc.getStationId();

        for (String station: stationID) {
            html = html + "<option>" + station + "</option>";
        }

        html = html + "      </select>";
        html = html + "   </div>";

        html = html + "<div class='form-group'>";
        html = html + "<label for='start1_drop'>Select the first start date (Dropdown) </label>";
        html = html + "<input type='date' id='start1_drop' min='1970-01-01' max='2020-12-09' required>";
        html = html + "</label>";
        html = html + "</div>";

        html = html + "<div class='form-group'>";
        html = html + "<label for='end1_drop'>Select the first end date (Dropdown) </label>";
        html = html + "<input type='date' id='end1_drop' min='1970-01-01' max='2020-12-09' required>";
        html = html + "</label>";
        html = html + "</div>";

        html = html + "<div class='form-group'>";
        html = html + "<label for='start2_drop'>Select the second start date (Dropdown) </label>";
        html = html + "<input type='date' id='start1_drop' min='1970-01-01' max='2020-12-09' required>";
        html = html + "</label>";
        html = html + "</div>";

        html = html + "<div class='form-group'>";
        html = html + "<label for='end1_drop'>Select the second end date (Dropdown) </label>";
        html = html + "<input type='date' id='end2_drop' min='1970-01-01' max='2020-12-09' required>";
        html = html + "</label>";
        html = html + "</div>";

        html = html + "   <button type='submit'>Submit</button>";

        html = html + "</form>";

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

}
