package shapeapp;
import java.util.ArrayList; 

import java.util.Scanner;

public class shapeApp {

	public static void main(String[] args) {
	 

		        Scanner sc = new Scanner(System.in); 

		        ArrayList<Circle> shapes = new ArrayList<>(); 

		 

		        System.out.println("Enter shapes as 'CIRCLE:radius' or 'CYLINDER:radius,height'"); 

		        System.out.println("Type 'STOP' to finish."); 

		 

		        while (true) { 

		            System.out.print("Enter: "); 

		            String input = sc.nextLine().trim(); 

		 

		            if (input.equalsIgnoreCase("STOP")) { 

		                break; 

		            } 

		 

		            try { 

		                String[] parts = input.split(":"); 

		                String type = parts[0].trim().toUpperCase(); 

		                String[] values = parts[1].split(","); 

		 

		                if (type.equals("CIRCLE") && values.length == 1) { 

		                    shapes.add(new Circle(values[0])); 

		                } else if (type.equals("CYLINDER") && values.length == 2) { 

		                    shapes.add(new Cylinder(values[0], values[1])); 

		                } else { 

		                    System.out.println("Invalid format!"); 

		                } 

		 

		            } catch (ArrayIndexOutOfBoundsException e) { 

		                System.out.println("Wrong format. Use CIRCLE:radius or CYLINDER:radius,height"); 

		            } catch (InvalidDimensionException e) { 

		                System.out.println("Error: " + e.getMessage()); 

		            } catch (Exception e) { 

		                System.out.println("Unexpected error: " + e.getMessage()); 

		            } finally { 

		                System.out.println("Processing complete."); 

		            } 

		        } 

		 

		        // Polymorphism: Circle list holds Cylinder objects too 

		        System.out.println("\nStored Shapes:"); 

		        for (Circle shape : shapes) { 

		            System.out.println(shape); // calls overridden toString() 

		        } 

		 

		        sc.close(); 

		        shapes = null; // help garbage collection 

		    } 

		}


