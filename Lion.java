package assignment6;
import java.util.Objects;

public class Lion implements Animal {
    
    private String name;
    private int age;
    private String species;
    private String color;

   
    public Lion(String name, int age, String species, String color) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
    }

    @Override
	public void move() {
    	System.out.println(" and jumps");
    }
	
    @Override
	public void makeSound() {
    	System.out.print(name + " roars");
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
    	Lion lion = (Lion) o;
		if (this.name.equals(lion.name) && this.age == lion.age && this.species.equals(lion.species)
    			&& this.color.equals(lion.color)) {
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