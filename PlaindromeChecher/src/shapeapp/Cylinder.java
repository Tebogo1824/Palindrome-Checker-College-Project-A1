package shapeapp;

public class Cylinder extends Circle{
	

	 //Cylinder extends Circle and adds height. 

	 

	

	    private double height; 

	 

	    public Cylinder(String radiusStr, String heightStr) throws InvalidDimensionException { 

	        super(radiusStr); 

	        try { 

	            this.height = Double.parseDouble(heightStr.trim()); 

	            if (this.height < 0) { 

	                throw new InvalidDimensionException("Height cannot be negative"); 

	            } 

	        } catch (NumberFormatException e) { 

	            throw new InvalidDimensionException("Invalid height format"); 

	        } 

	    } 

	 

	    @Override 

	    public double calculateArea() { 

	        // Surface area = 2πr² + 2πrh 

	        return 2 * Math.PI * getRadius() * (getRadius() + height); 

	    } 

	 

	    @Override 

	    public String toString() { 

	        return String.format("Cylinder: radius = %.2f, height = %.2f, surface area = %.2f", 

	                             getRadius(), height, calculateArea()); 

	    } 

	} 

}
