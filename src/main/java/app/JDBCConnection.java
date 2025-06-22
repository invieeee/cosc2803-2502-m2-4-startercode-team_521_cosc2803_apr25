package app;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

/**
 * Class for Managing the JDBC Connection to a SQLLite Database.
 * Allows SQL queries to be used with the SQLLite Databse in Java.
 *
 * @author Santha Sumanasekara, 2021. email: santha.sumanasekara@rmit.edu.au
 * @author Timothy Wiley, 2023. email: timothy.wiley@rmit.edu.au
 * @author Halil Ali, 2024. email: halil.ali@rmit.edu.au
 * @editor David Eccles, 2025 email: david.eccles@rmit.edu
 */

public class JDBCConnection {

    // Name of database file (contained in database folder) (TESTING FILE)
    public static final String DATABASE = "jdbc:sqlite:database/climateTesting.db";

    //name of database file (contained in database folder) (ACTUAL FILE)
    //public static final String DATABASE = "cosc2803-2502-apr25-studio-project/cosc2803-2502-apr25-studio-project/database/climate.db";
    /**
     * This creates a JDBC Object so we can keep talking to the database
     */
    public JDBCConnection() {
        System.out.println("Created JDBC Connection Object");
        System.out.println("Current working directory: " + System.getProperty("user.dir"));
    }

    /**
     * Get all of the Flag Descriptions
     */

     //--------------------------------------Functions written for PageEquip.java-----------------------------------------------------//
    public ArrayList<FLAG> getFlags() {
        // Create the ArrayList of FlagQuality objects to return
        // Create an array called flags
        ArrayList<FLAG> flags = new ArrayList<FLAG>();

        // Setup the variable for the JDBC connection
        Connection connection = null;

        try {
            // Connect to JDBC database
            connection = DriverManager.getConnection(DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            // put in a timeout incase the db is not running
            statement.setQueryTimeout(30);

            // The SQL Query to be executed 
            String query = "SELECT * FROM FlagQuality";
            
            // Put the SQL results into a result set
            ResultSet results = statement.executeQuery(query);

            // Process all of the results
            while (results.next()) {
                // Lookup the columns we need
                String flagtype     = results.getString("flag");
                String description  = results.getString("description");

                // Create an FLAG Object
                FLAG flagsObj = new FLAG(flagtype, description);

                // Add the FLAG object to the flags array
                flags.add(flagsObj);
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

        // Finally we return all of the countries
        return flags;
    }

    public ArrayList<description> getDescriptions() {
        // Create the ArrayList of FlagQuality objects to return
        // Create an array called flags
        ArrayList<description> data = new ArrayList<description>();

        // Setup the variable for the JDBC connection
        Connection connection = null;

        try {
            // Connect to JDBC database
            connection = DriverManager.getConnection(DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            // put in a timeout incase the db is not running
            statement.setQueryTimeout(30);

            // The SQL Query to be executed 
            String query = "select * from Descriptions;";
            
            // Put the SQL results into a result set
            ResultSet results = statement.executeQuery(query);

            // Process all of the results
            while (results.next()) {
                // Lookup the columns we need
                String dataset     = results.getString("dataset");
                String desc  = results.getString("description");

                // Create an FLAG Object
                description descObj = new description(dataset, desc);

                // Add the FLAG object to the flags array
                data.add(descObj);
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

        // Finally we return all of the countries
        return data;
    }
   
    public int getTotalDataCont() {
        // Create the ArrayList of FlagQuality objects to return
        // Create an array called flags
        int data = 0;

        // Setup the variable for the JDBC connection
        Connection connection = null;

        try {
            // Connect to JDBC database
            connection = DriverManager.getConnection(DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            // put in a timeout incase the db is not running
            statement.setQueryTimeout(30);

            // The SQL Query to be executed 
            String query = """
                            select ceiling(((
                                count(Precipitation) + Count(RainDaysNum) + count(RainDaysMeasure) + Count(Evaporation) +
                                count(EvaporationDaysNum) + Count(MaxTemp) + count(MaxTempDays) + Count(MinTemp) +
                                count(MinTempDays) + Count(Sunshine) + 
                                count(Humid00) + count(Humid03) + count(Humid06) + count(Humid09) + 
                                count(Humid12) + count(Humid15) + count(Humid18) + count(Humid21) +  
                                count(OKTA00) + count(OKTA03) + count(OKTA06) + count(OKTA09) +    
                                count(OKTA12) + count(OKTA15) + count(OKTA18) + count(OKTA21))/10000000.0)) * 10
                            from weatherstation;
                           
                           """ 

            ;
            
            // Put the SQL results into a result set
            ResultSet results = statement.executeQuery(query);

            // Process all of the results
            data = results.getInt(1);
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

        // Finally we return all of the countries
        return data;
    }
    
    public int getTotalWeatherStations() {
        // Create the ArrayList of FlagQuality objects to return
        // Create an array called flags
        int data = 0;

        // Setup the variable for the JDBC connection
        Connection connection = null;

        try {
            // Connect to JDBC database
            connection = DriverManager.getConnection(DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            // put in a timeout incase the db is not running
            statement.setQueryTimeout(30);

            // The SQL Query to be executed 
            String query = """
                            select count(site) from location;
                           
                           """ 

            ;
            
            // Put the SQL results into a result set
            ResultSet results = statement.executeQuery(query);

            // Process all of the results
            data = results.getInt(1);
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

        // Finally we return all of the countries
        return data;
    }
    
    public int getTotalYearSpan() {
        // Create the ArrayList of FlagQuality objects to return
        // Create an array called flags
        int data = 0;

        // Setup the variable for the JDBC connection
        Connection connection = null;

        try {
            // Connect to JDBC database
            connection = DriverManager.getConnection(DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            // put in a timeout incase the db is not running
            statement.setQueryTimeout(30);

            // The SQL Query to be executed 
            String query = """
                            select max([year ]) - min([year ]) from dateTime;
                           
                           """ 

            ;
            
            // Put the SQL results into a result set
            ResultSet results = statement.executeQuery(query);

            // Process all of the results
            data = results.getInt(1);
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

        // Finally we return all of the countries
        return data;
    }

    //--------------------------------------- PageEquip.java functions End -----------------------------------------------------------//

    public String getPersonaHTML(String name, String imageURL) {

        // Create the ArrayList to return - of Strings for the movie titles
        String html = "";

        // Setup the variable for the JDBC connection
        Connection connection = null;

        try {
            // Connect to JDBC database
            connection = DriverManager.getConnection(DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            // The Query
            String query = "SELECT * FROM Personas WHERE Name = '" + name + "'";

            // Get Result
            ResultSet results = statement.executeQuery(query);
            System.out.println(results);

            if (results.next()) {
                String personaName = results.getString("Name");
                int age = results.getInt("Age");
                String gender = results.getString("Gender");
                String ethnicity = results.getString("Ethnicity");
                String background = results.getString("Background");
                String needs = results.getString("Needs");
                String goals = results.getString("Goals");
                String skills = results.getString("SkillsandExperience");

                html = html + "<div style='width: 32%; padding: 20px; border: 2px solid #ccc; border-radius: 10px; background-color: #f9f9f9; position: relative;'>";
                html = html + "<img src='" + imageURL + "' alt='" + personaName + "' style='position: absolute; top: 10px; right: 10px; width: 100px; height: 100px; object-fit: cover; border-radius: 50%; border: 2px solid #ccc;'>";



                html = html + "<h3>" + personaName + "</h3>";
                html = html + "<p><strong>Age:</strong> " + age + "</p>";
                html = html + "<p><strong>Gender:</strong> " + gender + "</p>";
                html = html + "<p><strong>Ethnicity:</strong> " + ethnicity + "</p>";
                html = html + "<p><strong>Background:</strong> " + background + "</p>";
                html = html + "<p><strong>Needs:</strong> " + needs + "</p>";
                html = html + "<p><strong>Goals:</strong> " + goals + "</p>";
                html = html + "<p><strong>Skills and experience:</strong> " + skills + "</p>";
                html = html + "</div>";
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

        // Finally we return all of the movie titles
        return html;
    }


    /*-----------------------------JDBCConnection for PageIndex--------------------------- */
    public String LowestTemperature() {
        // Create the ArrayList of FLAG objects to return
        String LowestTemperature = "";

        // Setup the variable for the JDBC connection
        Connection connection = null;

        try {
            // Connect to JDBC data base
            connection = DriverManager.getConnection(DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            // The Query
            String query = """
                        SELECT l.name AS WSLow, MIN(ws.mintemp) AS MinTemp FROM LOCATION As l
                        JOIN WEATHERSTATION AS ws ON l.site = ws.stationid
                        WHERE ws.mintemp in (
                        SELECT MIN(mintemp)
                        FROM WEATHERSTATION);
            """;
            
            // Get Result
            ResultSet results = statement.executeQuery(query);

            String WSLowTemp = results.getString("WSLow");
            String LowTemp = results.getString("MinTemp");

            LowestTemperature = WSLowTemp + ", " + LowTemp + "\u00B0C";
            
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
        return LowestTemperature;
    }

    public String HighestRainfall() {
        // Create the ArrayList of FLAG objects to return
        String HighestRainfall="";

        // Setup the variable for the JDBC connection
        Connection connection = null;

        try {
            // Connect to JDBC data base
            connection = DriverManager.getConnection(DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            // The Query
            String query = """
                        SELECT l.name AS WSHighRain, MAX(ws.precipitation) AS HighRain
                        FROM LOCATION As l
                        JOIN WEATHERSTATION AS ws ON l.site = ws.stationid
                        WHERE ws.precipitation in (
                        SELECT MAX(precipitation)
                        FROM WEATHERSTATION);
            """;
            
            // Get Result
            ResultSet results = statement.executeQuery(query);

            String WSHighRain = results.getString("WSHighRain");
            String HighRain = results.getString("HighRain");

            HighestRainfall = WSHighRain + ", " + HighRain + "mm";
            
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
        return HighestRainfall;
    }

/*---------------------------------End of JDBCConnection for PageIndex----------------------- */

    public String getStudentsHTML(String subtask) {

        // Create the ArrayList to return - of Strings for the movie titles
        String html = "";

        // Setup the variable for the JDBC connection
        Connection connection = null;

        try {
            // Connect to JDBC database
            connection = DriverManager.getConnection(DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            // The Query
            String query = "SELECT * FROM Student WHERE Subtask = '" + subtask + "'";

            // Get Result
            ResultSet results = statement.executeQuery(query);
            System.out.println(results);

            if (results.next()) {
                String studentID = results.getString("StudentID");
                String studentName = results.getString("StudentName");
                String task = results.getString("Subtask"); 

                html = html + "<div style='width: 30%; padding: 15px; border: 1px solid #aaa; border-radius: 8px; background-color: #eef2f3; font-size: 14px;'>";
                html = html + "<p><strong>" + studentID + "</strong> - " + studentName + " did subtask " + task + "</p>";
                html = html + "</div>";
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
        // Finally we return all of the movie titles
        return html;
    }


    public String getAllStationIDsHTML(String selectName) {
        //String html = "<select name='" + selectName + "'>";
        String html = "";

        // Create the ArrayList to return - of Strings for the movie titles
        //String html = "<label for='stationID'>Select Station ID:</label>";
        //html = html + "<select name='stationID' id='stationID'>";

        // Setup the variable for the JDBC connection
        Connection connection = null;

        try {
            // Connect to JDBC database
            connection = DriverManager.getConnection(DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            // The Query
            String query = "SELECT DISTINCT StationID FROM WeatherStation ORDER BY StationID ASC";

            // Get Result
            ResultSet results = statement.executeQuery(query);
            System.out.println(results);

            html = html + "<label for='" + selectName + "'><strong>Select " + selectName + ":</strong></label><br>";
            html = html + "<select name='" + selectName + "'id='" + selectName + "'>";
            
            while (results.next()) {
                String stationID = results.getString("StationID");
                html = html + "<option value='" + stationID + "'>" + stationID + "</option>";
            }

            html = html + "</select><br><br>";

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
        // Finally we return all of the movie titles
        return html;
    }

    public String getAllDatesHTML(String selectName) {
        String html = "";

        // Create the ArrayList to return - of Strings for the movie titles
        //String html = "<label for='startDate'>Start Date:</label>";
        //html = html + "<select name='startDate' id='startDate'>";

        // Setup the variable for the JDBC connection
        Connection connection = null;

        try {
            // Connect to JDBC database
            connection = DriverManager.getConnection(DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            // The Query
            String query = "SELECT Date FROM WeatherStation ORDER BY Date";

            // Get Result
            ResultSet results = statement.executeQuery(query);
            System.out.println(results);

            html = html + "<label for='" + selectName + "'><strong>Select " + selectName + ":</strong></label><br>";
            html = html + "<select name='" + selectName + "'id='" + selectName + "'>";


            while (results.next()) {
                String date = results.getString("Date");
                html = html + "<option value='" + date + "'>" + date + "</option>";
            }

            html = html + "</select><br><br>";
            
            html = html + "<label for='endDate'>End Date:</label>";
            html = html + "<select name='endDate' id='endDate'>";

            results.beforeFirst();

            results = statement.executeQuery(query);
            while (results.next()) {
                String date = results.getString("Date");
                html = html + "<option value='" + date + "'>" + date + "</option>";
            }

            html = html + "</select><br><br>";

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
        // Finally we return all of the movie titles
        //html = html + "</select>";
        return html;
    }

    public String getClimateMetricsHTML() {

        // Create the ArrayList to return - of Strings for the movie titles
        String html = "";
        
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

        return html;
    }





    /*-------------------------------------------JDBCConnection for STA----------------------------------------------------- */

    public ArrayList<String> getAllStates() {
        // Create the ArrayList of FlagQuality objects to return
        // Create an array called flags
        ArrayList<String> states = new ArrayList<String>();

        // Setup the variable for the JDBC connection
        Connection connection = null;

        try {
            // Connect to JDBC database
            connection = DriverManager.getConnection(DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            // put in a timeout incase the db is not running
            statement.setQueryTimeout(30);

            // The SQL Query to be executed 
            String query = "SELECT distinct trim(upper(state)) AS state FROM location ORDER BY state;";
            
            // Put the SQL results into a result set
            ResultSet results = statement.executeQuery(query);

            // Process all of the results
            while (results.next()) {
                // Lookup the columns we need
                String StateName = results.getString(1);

                // Create an FLAG Object
                String StateObj = new String(StateName);

                // Add the FLAG object to the flags array
                states.add(StateObj);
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

        // Finally we return all of the countries
        return states;
    }

    //html version of metrics
    public String getMetrics() {
        // Create the ArrayList of FlagQuality objects to return
        // Create an array called flags
        String html ="";

        // Setup the variable for the JDBC connection
        html = html + "<option>Precipitation</option>";
        html = html + "<option>Evaporation</option>";
        html = html + "<option>MaxTemp</option>";
        html = html + "<option>MinTemp</option>";
        html = html + "<option>Humidity</option>";
        html = html + "<option>Sunshine</option>";
        html = html + "<option>Cloud Amount</option>";

        // Finally we return all of the countries
        return html;
    }

    public String T1Columns() {
        // Create the ArrayList of FlagQuality objects to return
        // Create an array called flags
        String html ="";

        // Setup the variable for the JDBC connection
        html = html + "<option value = 'site'>Site</option>";
        html = html + "<option value = 'name'>Name</option>";
        html = html + "<option value = 'region'>Region</option>";
        html = html + "<option value = 'lat'>latitude</option>";

        // Finally we return all of the countries
        return html;
    }

    public String T2Columns() {
        // Create the ArrayList of FlagQuality objects to return
        // Create an array called flags
        String html ="";

        // Setup the variable for the JDBC connection
        html = html + "<option value='l.region'>Region</option>";
        html = html + "<option value='numWS'>No. Of Weather Stations</option>";
        html = html + "<option value='AVGMetric'>Metric</option>";

        // Finally we return all of the countries
        return html;
    }

    public ArrayList<String> getStations(){
        ArrayList<String> stations = new ArrayList<String>();
        
        Connection connection = null;

        try {
            // Connect to JDBC database
            connection = DriverManager.getConnection(DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            // put in a timeout incase the db is not running
            statement.setQueryTimeout(30);

            // The SQL Query to be executed 
            String query = """
                            SELECT DISTINCT l.name
                            FROM location l
                            INNER JOIN weatherstation ws
                            ON l.site = ws.stationid
                            ORDER BY l.name asc;
                            """;
            
            // Put the SQL results into a result set
            ResultSet results = statement.executeQuery(query);

            // Process all of the results
            while (results.next()) {
                // Lookup the columns we need
                String stationName = results.getString("name");

                // Create an FLAG Object
                String stationObj = new String(stationName);

                // Add the FLAG object to the flags array
                stations.add(stationObj);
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

        // Finally we return all of the countries
        return stations;
    }
  /*-------------------------------------------end of JDBCConnection for STA---------------------------------------------- */  
























    public ArrayList<String> getFilteredData(String metric, String startStation, String endStation, String startDate, String endDate) {
        ArrayList<String> filteredData = new ArrayList<>();

        // Create the ArrayList to return - of Strings for the movie titles
        //String html = "";

        // Setup the variable for the JDBC connection
        Connection connection = null;

        try {
            // Connect to JDBC database
            connection = DriverManager.getConnection(DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            // The Query
            String query = "SELECT StationID, Date, " + metric + " FROM WeatherStation " + " WHERE StationID BETWEEN " + startStation + " AND " + endStation + " AND Date BETWEEN '" + startDate + "' AND '" + endDate + "'";


            // Get Result
            ResultSet results = statement.executeQuery(query);
            System.out.println(results);

            while (results.next()) {
                String stationID = results.getString("StationID");
                String date = results.getString("Date");
                String value = results.getString(metric);

                String row = "Station ID: " + stationID + " | Date: " + date + " | " + metric + ": " + value;
                filteredData.add(row);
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
        // Finally we return all of the movie titles
        return filteredData;
    }



    public ArrayList<String> getSummaryByState(String metric, String startStation, String endStation, String startDate, String endDate) {
        ArrayList<String> newResults = new ArrayList<>();

        // Create the ArrayList to return - of Strings for the movie titles
        //String html = "";

        // Setup the variable for the JDBC connection
        Connection connection = null;

        try {
            // Connect to JDBC database
            connection = DriverManager.getConnection(DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            // The Query
            String query = "SELECT l.state, SUM(w." + metric + ") AS total_metric FROM WeatherStation w JOIN Location l ON w.StationID = l.site WHERE w.StationID BETWEEN " + startStation + " AND " + endStation + " AND w.Date BETWEEN '" + startDate + "' AND '" + endDate + "' GROUP BY l.state";


            // Get Result
            ResultSet results = statement.executeQuery(query);
            System.out.println(results);

            while (results.next()) {
                String state = results.getString("State");
                String total = results.getString("total_metric");
                newResults.add("State: " + state + " | Total " + metric + ": " + total);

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
        // Finally we return all of the movie titles
        return newResults;
    }




    //------------------------------------- Functions for PageST2C.java ---------------------------------------------------------------//
    
    public String formatHumidity(String flag) { 
        String temp = "(CASE WHEN humid00Quality = '" +  flag + "' THEN humid00 ELSE NULL END +";
        temp += "CASE WHEN humid03Quality = '" + flag + "' THEN humid03 ELSE NULL END +";
        temp += "CASE WHEN humid06Quality = '" + flag + "' THEN humid06 ELSE NULL END +";
        temp += "CASE WHEN humid09Quality = '" + flag + "' THEN humid09 ELSE NULL END +";
        temp += "CASE WHEN humid12Quality = '" + flag + "' THEN humid12 ELSE NULL END +";
        temp += "CASE WHEN humid15Quality = '" + flag + "' THEN humid15 ELSE NULL END +";
        temp += "CASE WHEN humid18Quality = '" + flag + "' THEN humid18 ELSE NULL END +";
        temp += "CASE WHEN humid21Quality = '" + flag + "' THEN humid21 ELSE NULL END";
        temp += ") / ( "; 

        temp += "CASE WHEN humid00Quality = '" + flag + "' THEN 1 ELSE 0 END +";
        temp += "CASE WHEN humid03Quality = '" + flag + "' THEN 1 ELSE 0 END +";
        temp += "CASE WHEN humid06Quality = '" + flag + "' THEN 1 ELSE 0 END +";
        temp += "CASE WHEN humid09Quality = '" + flag + "' THEN 1 ELSE 0 END +";
        temp += "CASE WHEN humid12Quality = '" + flag + "' THEN 1 ELSE 0 END +";
        temp += "CASE WHEN humid15Quality = '" + flag + "' THEN 1 ELSE 0 END +";
        temp += "CASE WHEN humid18Quality = '" + flag + "' THEN 1 ELSE 0 END +";
        temp += "CASE WHEN humid21Quality = '" + flag + "' THEN 1 ELSE 0 END";
        temp += ") AS Humidity";
   
        return temp;
    }

     public String formatCloudAmount(String flag) { 
        String temp = "(CASE WHEN OKTA00Quality = '" +  flag + "' THEN OKTA00 ELSE NULL END +";
        temp += "CASE WHEN OKTA03Quality = '" + flag + "' THEN OKTA03 ELSE NULL END +";
        temp += "CASE WHEN OKTA06Quality = '" + flag + "' THEN OKTA06 ELSE NULL END +";
        temp += "CASE WHEN OKTA09Quality = '" + flag + "' THEN OKTA09 ELSE NULL END +";
        temp += "CASE WHEN OKTA12Quality = '" + flag + "' THEN OKTA12 ELSE NULL END +";
        temp += "CASE WHEN OKTA15Quality = '" + flag + "' THEN OKTA15 ELSE NULL END +";
        temp += "CASE WHEN OKTA18Quality = '" + flag + "' THEN OKTA18 ELSE NULL END +";
        temp += "CASE WHEN OKTA21Quality = '" + flag + "' THEN OKTA21 ELSE NULL END";
        temp += ") / ( "; 

        temp += "CASE WHEN OKTA00Quality = '" + flag + "' THEN 1 ELSE 0 END +";
        temp += "CASE WHEN OKTA03Quality = '" + flag + "' THEN 1 ELSE 0 END +";
        temp += "CASE WHEN OKTA06Quality = '" + flag + "' THEN 1 ELSE 0 END +";
        temp += "CASE WHEN OKTA09Quality = '" + flag + "' THEN 1 ELSE 0 END +";
        temp += "CASE WHEN OKTA12Quality = '" + flag + "' THEN 1 ELSE 0 END +";
        temp += "CASE WHEN OKTA15Quality = '" + flag + "' THEN 1 ELSE 0 END +";
        temp += "CASE WHEN OKTA18Quality = '" + flag + "' THEN 1 ELSE 0 END +";
        temp += "CASE WHEN OKTA21Quality = '" + flag + "' THEN 1 ELSE 0 END";
        temp += ") AS cloudamount";
   
        return temp;
    }

    public ArrayList<ArrayList<String>> getClimateDataQualityByFlag(String qualityFlag, String columnWanted, String startDate, String endDate) {
        ArrayList<ArrayList<String>> data = new ArrayList<>();  
        String extraQuery = ""; 
        boolean isExtra = false;   
        
        if (columnWanted.equals("Max Temp")) { 
            columnWanted = "MaxTemp";
        }

        if(columnWanted.equals("Min Temp")) { 
            columnWanted = "MinTemp";
        }

        if(columnWanted.equals("humidity")) { 
            extraQuery = formatHumidity(qualityFlag);
            isExtra = true;
        }

        if(columnWanted.equals("cloudamount")) { 
            extraQuery = formatCloudAmount(qualityFlag);
            isExtra = true; 
        }

        // Setup the variable for the JDBC connection
        Connection connection = null;

        try {
            // Connect to JDBC database
            connection = DriverManager.getConnection(DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            // put in a timeout incase the db is not running
            statement.setQueryTimeout(30);

            // The SQL Query to be executed 
            
            String query = "";
            if(isExtra) { 
                query = "SELECT stationID, date, " + extraQuery;
                query = query + " FROM WEATHERSTATION ";
                query = query +  "WHERE " + columnWanted + " is not null AND Date >= '" + startDate + "'AND Date <= '" + endDate + "'";
                System.out.println(query);
            }
            else { 
                query = "SELECT stationID, date, " + columnWanted; 
                query = query + " FROM WEATHERSTATION ";
                query = query +  "WHERE " + columnWanted + "Quality = '" + qualityFlag;
                query = query +  "' AND " + columnWanted + " is not null AND Date >= '" + startDate + "'AND Date <= '" + endDate + "'";
                System.out.println(query);
            }
            
            // Put the SQL results into a result set
            ResultSet results = statement.executeQuery(query);

            // Process all of the results
            while (results.next()) {
                // Lookup the columns we need
                String  weatherStation = results.getString("StationID");
                String date  = results.getString("Date");
                int value = results.getInt(columnWanted);

                String stringedValue = Integer.toString(value); 

                ArrayList<String> currRow = new ArrayList<String>(); 
                currRow.add(weatherStation);
                currRow.add(date); 
                currRow.add(stringedValue); 

                data.add(currRow);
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

        // Finally we return all of the countries
        return data;
    }

    public ArrayList<ArrayList<String>> getClimateDataByFLagSummary(String qualityFlag, String columnWanted, String startDate, String endDate) { 
        ArrayList<ArrayList<String>> data = new ArrayList<>();
        Connection connection = null;
        String extraQuery = ""; 
        boolean isExtra = false;  

        if (columnWanted.equals("Max Temp")) { 
            columnWanted = "MaxTemp";
        }

        if(columnWanted.equals("Min Temp")) { 
            columnWanted = "MinTemp";
        }

        if(columnWanted.equals("humidity")) { 
            extraQuery = formatHumidity(qualityFlag);
            isExtra = true;
        }

        if(columnWanted.equals("cloudamount")) { 
            extraQuery = formatCloudAmount(qualityFlag);
            isExtra = true; 
        }
        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            // The Query
            String query = "";
            if(isExtra) { 
                query = "SELECT l.state, count(*) as 'Station Count', " + extraQuery;
                query = query + " FROM weatherStation as ws JOIN location as l on ws.StationID = l.site ";
                query = query +  "WHERE " + columnWanted + " is not null AND Date >= '" + startDate + "'AND Date <= '" + endDate + "'";
                query = query + "group by l.state";
                System.out.println(query);
            }
            else { 
                query = "SELECT l.state, count(*) as 'Station Count'"; 
                query = query + " FROM weatherStation as ws JOIN location as l on ws.StationID = l.site ";
                query = query +  "WHERE " + columnWanted + "Quality = '" + qualityFlag;
                query = query +  "' AND " + columnWanted + " is not null AND Date >= '" + startDate + "'AND Date <= '" + endDate + "'";
                query = query + "group by l.state";
                System.out.println(query);
            }
            
            // Get Result
            ResultSet results = statement.executeQuery(query);
            while (results.next()) {
                // Lookup the columns we need
                String  state = results.getString("state");
                int count  = results.getInt("Station Count");
                String countString = Integer.toString(count);

                ArrayList<String> currRow = new ArrayList<>();

                currRow.add(state);
                currRow.add(countString); 

                data.add(currRow);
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
        return data;
    }
    
    //---------------------------------------- End of PageST2C.java functions ---------------------------------------------------------//

    //------------------------------------- Functions for PageST3C.java functions ----------------------------------------------------//
    public ArrayList<String> getDates (String increment, String startDate) { 
        ArrayList<String> dates = new ArrayList<>(); 
        dates.add(startDate);
        Integer tempInt = 0;

        if (increment.equals("1")) {  
            tempInt = Integer.valueOf(dates.get(0)); 
            tempInt += 1;
            dates.add(tempInt.toString());

            tempInt = Integer.valueOf(dates.get(1)); 
            tempInt += 1;
            dates.add(tempInt.toString());
        }
        else if (increment.equals("5")) { 

            tempInt = Integer.valueOf(dates.get(0)); 
            tempInt += 5;
            dates.add(tempInt.toString());

            tempInt = Integer.valueOf(dates.get(1)); 
            tempInt += 5;
            dates.add(tempInt.toString());
        }
        else if (increment.equals("10")) { 
            tempInt = Integer.valueOf(dates.get(0)); 
            tempInt += 10;
            dates.add(tempInt.toString());

            tempInt = Integer.valueOf(dates.get(1)); 
            tempInt += 10;
            dates.add(tempInt.toString());
        }
        else { 
            return dates;
        }

        return dates;
    }
    
    public ArrayList<ArrayList<String>> getMetricImpact(String date, String increment, String station, String selectMetric) { 

        ArrayList<ArrayList<String>> data = new ArrayList<>();
        System.out.println(increment);
        ArrayList<String> dates = getDates(increment, date);
        Connection connection = null;
        String query = "";


        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            // The Query
            query += "WITH sumData1 AS (";
            query += "SELECT stationID, date, AVG(Precipitation) AS Precipitation, AVG(evaporation) AS evap,";
            query += "AVG(MaxTemp) AS max, AVG(MinTemp) AS min, AVG(Sunshine) AS sun, ";
            query += "AVG((humid00 + humid03 + humid06 + humid09 + humid12 + humid15 + humid18 + humid21)/8) AS humid, ";
            query += "AVG((OKTA00 + OKTA03 + OKTA06 + OKTA09 + OKTA12 + OKTA15 + OKTA18 + OKTA21)/8) AS cloud ";
            query += "FROM weatherStation AS ws JOIN location as l on ws.stationid = l.site "; 
            query += "WHERE l.name = '" + station.toUpperCase() + "' AND ws.Date > '" + dates.get(0) + "' AND ws.Date < '" + dates.get(1) + "' ";
            query += "),";

            query += "sumData2 AS (";
            query += "SELECT stationID, date, AVG(Precipitation) AS Precipitation, AVG(evaporation) AS evap,";
            query += "AVG(MaxTemp) AS max, AVG(MinTemp) AS min, AVG(Sunshine) AS sun, ";
            query += "AVG((humid00 + humid03 + humid06 + humid09 + humid12 + humid15 + humid18 + humid21)/8) AS humid, ";
            query += "AVG((OKTA00 + OKTA03 + OKTA06 + OKTA09 + OKTA12 + OKTA15 + OKTA18 + OKTA21)/8) AS cloud ";
            query += "FROM weatherStation AS ws JOIN location as l on ws.stationid = l.site "; 
            query += "WHERE l.name = '" + station.toUpperCase() + "' AND ws.Date > '" + dates.get(1) + "' AND ws.Date < '" + dates.get(2) + "' ";
            query += "), ";

            query += """
                    compare AS (
                        SELECT round(sd1.Precipitation, 2) AS Precipitation1, round(sd2.Precipitation, 2) AS Precipitation2, round( ( (sd2.Precipitation - sd1.Precipitation) / sd1.Precipitation) * 100, 2) AS PrecipitationChange,
                            round(sd1.evap, 2) AS Evap1, round(sd2.evap, 2) AS Evap2, round( ( (sd2.evap - sd1.evap) / sd1.evap) * 100 , 2) AS EvaporationChange,
                            round(sd1.max, 2) AS MaxTemp1, round(sd2.max, 2) AS MaxTemp2, round( ( (sd2.max - sd1.max) / sd1.max) * 100 , 2) AS MaxTempChange,
                            round(sd1.min, 2) AS MinTemp1, round(sd2.min, 2) AS MinTemp2, round( ( (sd2.min - sd1.min) / sd1.min) * 100 , 2) AS MinTempChange,
                            round(sd1.sun, 2) AS Sun1, round(sd2.sun, 2) AS Sun2, round( ( (sd2.sun - sd1.sun) / sd1.sun) * 100 , 2) AS SunshineChange,
                            round(sd1.humid, 2) AS Humid1, round(sd2.humid, 2) AS Humid2, round( ( (sd2.humid - sd1.humid) / sd1.humid) * 100 , 2) AS HumidityChange,
                            round(sd1.cloud, 2) AS Cloud1, round(sd2.cloud, 2) AS Cloud2, round( ( (sd2.cloud - sd1.cloud) / sd1.cloud) * 100 , 2) AS CloudAmountChange
                        FROM sumData1 AS sd1 JOIN sumdata2 AS sd2
                    ),

                    """;
            query += "combined AS (";
            query += "SELECT Precipitation1, Precipitation2, PrecipitationChange, round( ("+ selectMetric + "Change - PrecipitationChange), 2) AS comparePrecipitation, ";
            query += "Evap1, Evap2, EvaporationChange, round( ("+ selectMetric + "Change - EvaporationChange), 2) AS compareEvap, "; 
            query += "MaxTemp1, MaxTemp2, MaxTempChange, round( ("+ selectMetric + "Change - MaxTempChange), 2) AS compareMaxTemp, ";
            query += "MinTemp1, MinTemp2, MinTempChange, round( ("+ selectMetric + "Change - MinTempChange), 2) AS compareMinTemp, ";
            query += "Sun1, Sun2, SunshineChange, round( ("+ selectMetric + "Change - SunshineChange), 2) AS compareSunshine, "; 
            query += "Humid1, Humid2, HumidityChange, round( ("+ selectMetric + "Change - HumidityChange), 2) AS compareHumidity, ";
            query += "Cloud1, Cloud2, CloudAmountChange, round( ("+ selectMetric + "Change - CloudAmountChange), 2) AS compareCloudAmount";
            query += " FROM compare)";

            query += """
                    SELECT * 
                    FROM (
                        SELECT 'Precipitation' AS Metric, Precipitation1 AS Value1, Precipitation2 AS Value2, PrecipitationChange AS ChangePercent, comparePrecipitation AS CompareChange FROM combined
                            UNION ALL
                        SELECT 'Evaporation', Evap1, Evap2, EvaporationChange, compareEvap FROM combined
                            UNION ALL
                        SELECT 'MaxTemp', MaxTemp1, MaxTemp2, MaxTempChange, compareMaxTemp FROM combined
                            UNION ALL
                        SELECT 'MinTemp', MinTemp1, MinTemp2, MinTempChange, compareMinTemp FROM combined
                            UNION ALL
                        SELECT 'Sunshine', Sun1, Sun2, SunshineChange, compareSunshine FROM combined
                            UNION ALL
                        SELECT 'Humidity', Humid1, Humid2, HumidityChange, compareHumidity FROM combined
                            UNION ALL
                        SELECT 'CloudAmount', Cloud1, Cloud2, CloudAmountChange, compareCloudAmount FROM combined      
                        ) AS results 
                         WHERE CompareChange IS NOT NULL 
                         ORDER BY CompareChange
                    """;
            // Get Result
            ResultSet results = statement.executeQuery(query);
            while (results.next()) {
                // Lookup the columns we need
                String  metric = results.getString("Metric");
                double value1  = results.getDouble("Value1");
                double value2 = results.getDouble("Value2"); 
                double changePercent = results.getDouble("ChangePercent");
                double compareChange = results.getDouble("CompareChange"); 
                
                String value1String = Double.toString(value1);
                String value2String = Double.toString(value2);
                String changeString = Double.toString(changePercent);
                String compareString;


                if (metric.equals(selectMetric)) { 
                    compareString = "Selected Metric";
                }
                else if (compareChange < 0) { 
                    compareString = "Negative Correlation";
                }
                else if (compareChange > 0){ 
                    compareString = "Positive Correlation"; 
                }
                else { 
                    compareString = "Neutral Correlation";
                }

                ArrayList<String> currRow = new ArrayList<>();

                currRow.add(metric);
                currRow.add(value1String); 
                currRow.add(value2String); 
                currRow.add(changeString); 
                currRow.add(compareString);
                data.add(currRow);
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
        return data;
    }

    public ArrayList<String> getLocationNames() { 
        ArrayList<String> data = new ArrayList<>();
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            // The Query
            String query = "Select DISTINCT name from Location Order BY name asc ";
            
            // Get Result
            ResultSet results = statement.executeQuery(query);
            while (results.next()) {
                // Lookup the columns we need
                String  location = results.getString("name");

                data.add(location);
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

        // Finally we return all of the locations  
        return data;
    }

public ArrayList<Integer> getYears() { 
        ArrayList<Integer> data = new ArrayList<>();
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            // The Query
            String query = "Select DISTINCT [year ] as year from DateTime Order BY [year ] asc ";
            
            // Get Result
            ResultSet results = statement.executeQuery(query);
            while (results.next()) {
                // Lookup the columns we need
                Integer year = results.getInt("year");

                data.add(year);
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

        // Finally we return all of the locations  
        return data;
}






public String getClimateComparison(String startDate1, String endDate1, String startDate2, String endDate2, String referenceMetric, String[] compareMetrics) {

        String html = "<table border='1' style='border-collapse: collapse; width: 100%;'>";
        html = html + "<tr><th>Metric</th><th>Total (" + startDate1 + " to " + endDate1 + ")</th><th>Total (" + startDate2 + " to " + endDate2 + ")</th><th>% Change</th><th>Difference from " + referenceMetric + "</th></tr>";

        Connection connection = null;
        Statement statement = null;
        ResultSet resultSet1 = null;
        ResultSet resultSet2 = null;

        double refTotal1 = 0;
        double refTotal2 = 0;

        double[] total1 = new double[compareMetrics.length];
        double[] total2 = new double[compareMetrics.length];
        
        try {
            // Connect to JDBC database
            connection = DriverManager.getConnection(DATABASE);

            // Prepare a new SQL Query & Set a timeout
            statement = connection.createStatement();
            statement.setQueryTimeout(30);


            StringBuilder selectBuilder = new StringBuilder();
            selectBuilder.append("SUM(").append(referenceMetric).append(") AS ref");
            for (int i = 0; i < compareMetrics.length; i++) {
                selectBuilder.append(", SUM(").append(compareMetrics[i]).append(") AS metric").append(i);
            }

            String query1 = "SELECT " + selectBuilder + " FROM WeatherStation WHERE Date >= '" + startDate1 + "' AND Date <= '" + endDate1 + "'";
            resultSet1 = statement.executeQuery(query1);
            if (resultSet1.next()) {
                refTotal1 = resultSet1.getDouble("ref");
                for (int i = 0; i < compareMetrics.length; i++) {
                    total1[i] = resultSet1.getDouble("metric" + i);
                }
            }

            String query2 = "SELECT " + selectBuilder + " FROM WeatherStation WHERE Date >= '" + startDate2 + "' AND Date <= '" + endDate2 + "'";
            resultSet2 = statement.executeQuery(query2);
            if (resultSet2.next()) {
                refTotal2 = resultSet2.getDouble("ref");
                for (int i = 0; i < compareMetrics.length; i++) {
                    total2[i] = resultSet2.getDouble("metric" + i);
                }
            }

            double refChange = ((refTotal2 - refTotal1) / refTotal1) * 100;
            html = html + "<tr><td><b>" + referenceMetric + "</b></td>";
            html = html + "<td><b>" + String.format("%.2f", refTotal1) + "</b></td>";
            html = html + "<td><b>" + String.format("%.2f", refTotal2) + "</b></td>";
            html = html + "<td><b>" + String.format("%+.2f%%", refChange) + "</b></td>";
            html = html + "<td><b>0%</b></td></tr>";

            for (int i = 0; i < compareMetrics.length; i++) {
                String metric = compareMetrics[i];
                double change = ((total2[i] - total1[i]) / total1[i]) * 100;
                double diffFromRef = change - refChange;

                html = html + "<tr><td>" + metric + "</td>";
                html = html + "<td>" + String.format("%.2f", total1[i]) + "</td>";
                html = html + "<td>" + String.format("%.2f", total2[i]) + "</td>";
                html = html + "<td>" + String.format("%+.2f%%", change) + "</td>";
                html = html + "<td>" + String.format("%+.2f%%", diffFromRef) + "</td></tr>";
            }

            html = html + "</table>";
        
         } catch (SQLException e) {
        
             System.err.println(e.getMessage());
         } finally {
             try { if (resultSet1 != null) resultSet1.close(); } catch (SQLException e) {}
             try { if (resultSet2 != null) resultSet1.close(); } catch (SQLException e) {}
             try { if (statement != null) statement.close(); } catch (SQLException e) {}
             try { if (connection != null) connection.close(); } catch (SQLException e) {}
         }

        return html;
    }
}
