package assignment6;
public class TicketingOffice implements Building {
	//instance variables
    private String color;
    private double length;
    private double width;
    private String buildingType;

    //constructor
    public TicketingOffice(String color, double length, double width) {
        this.color = color;
        this.length = length;
        this.width = width;
        this.buildingType = "Ticketing Office";
    }

    @Override
	public void setSize(double l, double w) {
    	length = l;
    	width = w;
    }
        //Student Code

    @Override
	public double getLength() {
    	return length;
    }
        //Student Code

    @Override
	public double getWidth() {
    	return width;
    }
        //Student Code
    
    @Override
	public void setColor(String c) {
    	color = c;
    }
        //Student Code

    @Override
	public String getColor() {
    	return color;
    }
        //Student Code

    @Override
	public void setBuildingType(String b) {
    	buildingType = b;
    }
        //Student Code

    @Override
	public String getBuildingType() {
    	return buildingType;
    }
        //Student Code
    
    @Override
	public String toString() {
    	return "Color: "+color+"\nLength: "+length+"\nWidth: "+width+"\nBuilding: "+buildingType;
    }
        //Student Code

}