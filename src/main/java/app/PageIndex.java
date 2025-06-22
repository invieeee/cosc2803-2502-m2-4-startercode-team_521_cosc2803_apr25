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
 * @editor David Eccles, 2025. email: david.eccles@rmit.edu.au
 */
public class PageIndex implements Handler {

    // URL of this page relative to http://localhost:7001/
    public static final String URL = "/";

    @Override
    public void handle(Context context) throws Exception {

        //JDBC Connection without try and catch
        JDBCConnection jdbc = new JDBCConnection();

        // Create a simple HTML webpage in a String
          String html = "<!DOCTYPE html>";

          html = html + "<html>";

        // Add some Header information
        html = html + "<head>" + 
               "<title>Homepage</title>";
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
                <h1>
                    <img src='OzClimate-logo.png' class='top-image' alt='Ozclimate logo' height='75'>
                    Homepage
                </h1>
            </div>
        """;

        // Add Div for page Content
        html = html + "<div class='content'>";

        html = html + "<div style='display: flex; justify-content: space-around; margin-top: 20px;'>";
        html = html + "<div style='width: 95%; padding: 20px; box-shadow: 0 0 5px grey; background-color: #ffffff; border-radius: 10px;'>";

        // Add HTML for the description about website
        html = html + """
            <h1>Anthropomorphic Climate Change</h1>
                <p>Based on the World Meteorological Organization (WMO), climate change is defined as the changes
                in climate that can be determined by the change or variance of climate metrics over a period of time. 
                The causes for climate change are not simple. Some of these causes could be internal or external factors 
                such as changes in the solar cycle or volcanic eruptions.
                </p><p>
                Anthropomorphic climate change in specific is known as human-induced climate change. It happens due to 
                human activities influencing climate trends. Examples of some of these human activities are burning fossil 
                fuels, deforestation, land use change, livestock management, fertilisation of soil, waste management and 
                industrial processes. Anthropomorphic climate change has rapidly increased the changes in several climate metrics. 
                Some of these signifiers that will be covered in this website are increased minimum and maximum temperatures over 
                time, increased rainfall as more water enters the atmosphere, increased humidity, and etc.
                </br></br>
                <img src="https://www.globalreporting.org/media/blrifqjg/climate-change-drought.jpg" style='height: 200px;'></img>
                <img src="https://www.epa.gov/system/files/styles/gallery_medium/private/images/2022-11/ella-ivanescu-JbfhNrpQ_dw-unsplash.jpg?h=4456d79c&itok=Xt76mV99" style="height: 200px;"></img>
                </p>
            """;
        
        html = html +"</div>" + "</div>";

        html = html + "<div style='display: flex; flex-direction: row; justify-content: space-around; margin-top: 20px;'>";
        html = html + "<div style='width: 45%; padding: 80px 0; box-shadow: 0 0 5px grey; background-color: #ffffff; border-radius: 10px;'>";
        html = html + "<h2>Data is available from </br>the year 1970 to 2020!</h2>";
        html = html + "</div>";

        html = html +     "<div style='width: 45%; padding: 20px; box-shadow: 0 0 5px grey; background-color: #ffffff; border-radius:10px'>";

        //Add HTML for the year range for available data and highlighted topics
        html = html + """
            <h3>Content available on this website:</h3>
            <ul style='text-align: left;'> 
                <li>Our Mission</li>
                <li>Summary of our data</li>
                <li>Focus view of climate by weather station</li>
                <li>Focus view of climate change by climate metric</li>
                <li>Threats to climate data quality</li>
                <li>Exploring similarities between weather stations</li>
                <li>Exploring similarities in Climate Metrics</li>
                <li>Exploring the impact one metric has on other metrics</li>
            </ul>
            """;
        
        html = html + "</div>" + "</div>";

        html = html + "<div style='display: flex; justify-content: space-around; margin-top: 20px;'>";
        html = html + "<div style='width: 45%; padding: 20px; box-shadow: 0 0 5px grey; background-color: #ffffff; border-radius: 10px;'>";

        // Get the ArrayList of Strings of all FLAGs
        ArrayList<String> flagNames = getFlags();
        //ArrayList<FLAG> flagNames = jdbc.getFlags();

        // Add HTML for the FLAG list
        html = html + "<h2>All quality measurement flags in the climate database</h2>" + "<ul style='text-align:left;'>";

        // Finally we can print out all of the FLAGs
        for (String name : flagNames) {
            html = html + "<li>" + name + "</li>";
        }

        // Finish the List HTML
        html = html + "</ul>";

        html = html + "</div>";

        html = html + "<div style='color: white; width: 45%; padding: 20px; box-shadow: 0 0 5px grey; background-color: #1D4542; border-radius: 10px;'>";

        //Add HTML for weather station with lowest temp
        String WSLowTemp = jdbc.LowestTemperature();
        //String WSHighTemp = WSHighTemp();
        html = html + "<h3>Weather station that has the lowest recorded temperature: </h3>" + WSLowTemp;

        //Add HTML for weather station with the highest rainfall
        String WSHighRain = jdbc.HighestRainfall();
        html = html + "<h3> Weather station that has the highest recorded rainfall measurement: </h3>" + WSHighRain;

        html = html + "</div>" + "</div>";

        html = html + "</br>";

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

    /**
     * Get the flags and their descriptors from the database.
     */
    public ArrayList<String> getFlags() {
        // Create the ArrayList of FLAG objects to return
        ArrayList<String> flags = new ArrayList<String>();

        // Setup the variable for the JDBC connection
        Connection connection = null;

        try {
            // Connect to JDBC data base
            connection = DriverManager.getConnection(JDBCConnection.DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            // The Query
            String query = "SELECT * FROM FlagQuality";
            
            // Get Result
            ResultSet results = statement.executeQuery(query);

            // Process all of the results
            while (results.next()) {
                String flag  = results.getString("flag");

                // Add the flag object to the array
                flags.add(flag);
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

        // Finally we return all of the flags
        return flags;
    }

    /*public String WSHighTemp() {
        // Create the ArrayList of FLAG objects to return
        String WSHighTemp="";

        // Setup the variable for the JDBC connection
        Connection connection = null;

        try {
            // Connect to JDBC data base
            connection = DriverManager.getConnection(JDBCConnection.DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            // The Query
            String query = """
                        SELECT l.name FROM LOCATION As l
                        JOIN WEATHERSTATION AS ws ON l.site = ws.stationid
                        WHERE ws.maxtemp in (
                        SELECT MAX(maxtemp)
                        FROM WEATHERSTATION);
            """;
            
            // Get Result
            ResultSet results = statement.executeQuery(query);

            WSHighTemp = results.getString(1);
            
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

        // Finally we return all of the flags
        return WSHighTemp;
    }*/
}