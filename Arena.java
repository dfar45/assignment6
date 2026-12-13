package assignment6;
public class Arena implements Building {
    
    private String color;
    private double length;
    private double width;
    private String buildingType;

    
    public Arena(String color, double length, double width) {
        this.color = color;
        this.length = length;
        this.width = width;
        this.buildingType = "Arena";
    }

    @Override
	public void setSize(double l, double w) {
    	length = l;
    	width = w;
    }

    @Override
	public double getLength() {
    	return length;
    }

    @Override
	public double getWidth() {
    	return width;
    }

    @Override
	public void setColor(String c) {
    	color = c;
    }

    @Override
	public String getColor() {
    	return color;
    }

    @Override
	public void setBuildingType(String b) {
    	buildingType = b;
    }

    @Override
	public String getBuildingType() {
    	return buildingType;
    }

    @Override
	public String toString() {
    	return "Color: "+color+"\nLength: "+length+"\nWidth: "+width+"\nBuilding: "+buildingType;
    }
        
}
