package assignment6;
import java.util.Objects;

public class Horse implements Animal {
	
	
	private String name;
    private int age;
    private String species;
    private String color;
    
    
    public Horse(String name, int age, String species, String color) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
    }

    @Override
	public void move() {
    	System.out.println(" and gallops");
    }
	
    @Override
	public void makeSound() {
    	System.out.print(name+" neighs");
    }

    @Override
	public String getName() {
    	return name;
    }

    @Override
	public int getAge() {
    	return age;
    }
    
    public String getSpecies() {
    	return species;
    }
    
    public String getColor() {
    	return color;
    }
    
  
    @Override
	public boolean equals(Object o) {
    	boolean result;
    	Horse horse = (Horse) o;
		if (this.name.equals(horse.name) && this.age == horse.age && this.species.equals(horse.species)
    			&& this.color.equals(horse.color)) {
    		result = true;
    	} else {
    		result = false;
    	}
    	return result;
    }
	
    

    @Override
	public String toString() {
    	return "Name: "+name+"\nAge: "+age+"\nSpecies: "+species+"\nColor: "+color;
    }

 
}
