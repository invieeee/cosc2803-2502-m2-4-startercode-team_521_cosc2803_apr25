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
    public static final String DATABASE = "jdbc:sqlite:cosc2803-2502-apr25-studio-project/cosc2803-2502-apr25-studio-project/database/climateTesting.db";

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

    public String WSLowTemp() {
        // Create the ArrayList of FLAG objects to return
        String WSLowTemp="";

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
                        SELECT l.name FROM LOCATION As l
                        JOIN WEATHERSTATION AS ws ON l.site = ws.stationid
                        WHERE ws.mintemp in (
                        SELECT MIN(mintemp)
                        FROM WEATHERSTATION);
            """;
            
            // Get Result
            ResultSet results = statement.executeQuery(query);

            WSLowTemp = results.getString(1);
            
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
        return WSLowTemp;
    }

    public String WSHighRain() {
        // Create the ArrayList of FLAG objects to return
        String WSHighRain="";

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
                        SELECT l.name
                        FROM LOCATION As l
                        JOIN WEATHERSTATION AS ws ON l.site = ws.stationid
                        WHERE ws.precipitation in (
                        SELECT MAX(precipitation)
                        FROM WEATHERSTATION);
            """;
            
            // Get Result
            ResultSet results = statement.executeQuery(query);

            WSHighRain = results.getString(1);
            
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
        return WSHighRain;
    }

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
            String query = "SELECT DISTINCT StationID FROM WeatherStation ORDER BY StationID";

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
            String query = "SELECT distinct trim(upper(state)) AS state FROM location;";
            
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

    //Issue - not sure if the values should show jargon and the 3hr values
    /*public ArrayList<String> getAllMetrics() {
        // Create the ArrayList of FlagQuality objects to return
        // Create an array called flags
        ArrayList<String> metrics = new ArrayList<String>();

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
                            SELECT dataset FROM Descriptions
                            WHERE dataset IN
                            ('Precipitation', 'Evaporation', 'MaxTemp', 'MinTemp',
                            'Humid00', 'Humid06', 'Humid09', 'Humid12', 'Humid15',
                            'Humid18', 'Humid21', 'Sunshine', 'Okta00', 'Okta03',
                            'Okta06', 'Okta09', 'Okta12', 'Okta15', 'Okta18', 'Okta12',
                            'Okta15', 'Okta18', 'Okta21');
                            """;
            
            // Put the SQL results into a result set
            ResultSet results = statement.executeQuery(query);

            // Process all of the results
            while (results.next()) {
                // Lookup the columns we need
                String MetricName = results.getString(1);

                // Create an FLAG Object
                String MetricObj = new String(MetricName);

                // Add the FLAG object to the flags array
                metrics.add(MetricObj);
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
        return metrics;
    }*/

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

    public ArrayList<String> getStationId(){
        ArrayList<String> stationID = new ArrayList<String>();
        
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
                            SELECT DISTINCT l.site
                            FROM location l
                            INNER JOIN weatherstation ws
                            ON l.site = ws.stationid;
                            """;
            
            // Put the SQL results into a result set
            ResultSet results = statement.executeQuery(query);

            // Process all of the results
            while (results.next()) {
                // Lookup the columns we need
                String site = results.getString("site");

                // Create an FLAG Object
                String stationIDObj = new String(site);

                // Add the FLAG object to the flags array
                stationID.add(stationIDObj);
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
        return stationID;
    }
    
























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




    //-------------------------------------Functions for PageST2C.java---------------------------------------------------------------//
    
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
    
    //-------------------------------------End of PageST2C.java functions -----------------------------------------------------------//


}
