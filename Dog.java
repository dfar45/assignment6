package assignment6;
import java.util.Objects;

public class Dog implements Animal, Cloneable {
    
    private String name;
    private int age;
    protected String species;
    protected String color;

    
    public Dog(String name, int age, String species, String color) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
    }

    @Override
	public void move() {
    	System.out.println(" and flips");
    }
	
    @Override
	public void makeSound() {
    	System.out.print(name+" barks");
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
	public Dog clone() throws CloneNotSupportedException {
    	return (Dog) super.clone();
    }
     

    @Override
    public boolean equals(Object o) {
    	Dog dog = (Dog) o;
		boolean status;
    	if (this.name.equals(dog.name) && this.age == dog.age && this.species.equals(dog.species)
    			&& this.color.equals(dog.color)) {
    		status = true;
    	} else {
    		status = false;
    	}
    	return status;
    }

    @Override
	public String toString() {
    	return "Name: "+name+"\nAge: "+age+"\nSpecies: "+species+"\nColor: "+color;
    }
    
}