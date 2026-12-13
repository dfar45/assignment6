package assignment6;
import java.util.Objects;

public class Bird implements Animal {
	
    private String name;
    private int age;
    private String species;
    private String color;

    
    public Bird(String name, int age, String species, String color) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
    }

    @Override
	public void move() {
    	System.out.println(" and flies");
    }
    
    @Override
	public void makeSound() {
    	System.out.print(name + " calls");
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
    	Bird bird = (Bird) o;
		if (this.name.equals(bird.name) && this.age == bird.age && this.species.equals(bird.species)
    			&& this.color.equals(bird.color)) {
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