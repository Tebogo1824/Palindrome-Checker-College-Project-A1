package tempapp;
import java.io.*; 

import java.sql.*; 

import java.util.ArrayList; 

import java.util.Scanner; 


/** 

 * Temperature converter with file I/O, collections, threading, and JDBC. 

 */ 

public class TempConverter {
	 private static ArrayList<Double> conversions = new ArrayList<>(); 

	    private static final String FILE_NAME = "temperatures.txt"; 

	    private static final String DB_URL = "jdbc:sqlite:temperatures.db"; 


	public static void main(String[] args) {
		
          
		 

		        loadFromFile(); 

		        setupDatabase(); 

		 

		        Scanner sc = new Scanner(System.in); 

		 

		        Thread inputThread = new Thread(() -> { 

		            while (true) { 

		                System.out.print("Enter Celsius temp or 'exit': "); 

		                String input = sc.nextLine(); 

		 

		                if (input.equalsIgnoreCase("exit")) break; 

		 

		                try { 

		                    // String manipulation and validation 

		                    double celsius = Double.parseDouble(input.trim()); 

		                    double fahrenheit = convertToFahrenheit(celsius); 

		 

		                    synchronized (conversions) { 

		                        conversions.add(fahrenheit); 

		                    } 

		 

		                    System.out.printf("%.2f°C = %.2f°F%n", celsius, fahrenheit); 

		                    System.out.println("All conversions: " + conversions); 

		 

		                    // Start file write thread 

		                    Thread fileThread = new Thread(() -> writeToFile(fahrenheit)); 

		                    fileThread.start(); 

		 

		                    // Start DB write thread 

		                    Thread dbThread = new Thread(() -> saveToDatabase(celsius, fahrenheit)); 

		                    dbThread.start(); 

		 

		                } catch (NumberFormatException e) { 

		                    System.out.println("Invalid input! Enter a numeric value."); 

		                } 

		            } 

		        }); 

		 

		        inputThread.start(); 

		        sc.close(); 

		 

		        // Garbage collection hint 

		        sc = null; 

		    } 

		 

		    /** 

		     * Converts Celsius to Fahrenheit. 

		     */ 

		    public static double convertToFahrenheit(double celsius) { 

		        return (celsius * 9.0 / 5.0) + 32; 

		    } 

		 

		    /** 

		     * Writes temperature to file. 

		     */ 

		    public static synchronized void writeToFile(double temp) { 

		        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true))) { 

		            bw.write(String.valueOf(temp)); 

		            bw.newLine(); 

		        } catch (IOException e) { 

		            System.out.println("File write error: " + e.getMessage()); 

		        } 

		    } 

		 

		    /** 

		     * Loads previous temperatures from file. 

		     */ 

		    public static void loadFromFile() { 

		        File file = new File(FILE_NAME); 

		        if (!file.exists()) return; 

		 

		        try (BufferedReader br = new BufferedReader(new FileReader(file))) { 

		            String line; 

		            while ((line = br.readLine())!= null) { 

		                System.out.println("Loaded from file: " + line + "°F"); 

		            } 

		        } catch (IOException e) { 

		            System.out.println("File read error: " + e.getMessage()); 

		        } 

		    } 

		 

		    /** 

		     * Sets up SQLite database table. 

		     */ 

		    public static void setupDatabase() { 

		        String sql = "CREATE TABLE IF NOT EXISTS TemperatureRecords (" + 

		                     "id INTEGER PRIMARY KEY AUTOINCREMENT, " + 

		                     "celsius REAL, fahrenheit REAL)"; 

		        try (Connection conn = DriverManager.getConnection(DB_URL); 

		             Statement stmt = conn.createStatement()) { 

		            stmt.execute(sql); 

		        } catch (SQLException e) { 

		            System.out.println("DB setup error: " + e.getMessage()); 

		        } 

		    } 

		 

		    /** 

		     * Saves conversion to database. 

		     */ 

		    public static void saveToDatabase(double celsius, double fahrenheit) { 

		        String sql = "INSERT INTO TemperatureRecords(celsius, fahrenheit) VALUES (?,?)"; 

		        try (Connection conn = DriverManager.getConnection(DB_URL); 

		             PreparedStatement pstmt = conn.prepareStatement(sql)) { 

		            pstmt.setDouble(1, celsius); 

		            pstmt.setDouble(2, fahrenheit); 

		            pstmt.executeUpdate(); 

		        } catch (SQLException e) { 

		            System.out.println("DB insert error: " + e.getMessage()); 

		        } 

		    } 

		}


