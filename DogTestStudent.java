package assignment6;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class DogTestStudent {

    private Dog dog;

    @BeforeEach
    void setUp() {
    	dog = new Dog("Rusty", 5, "Great Dane", "Brown");
    }
    
    @Test
    void testConstructor() {
    	assertEquals("Rusty", dog.getName());
        assertEquals(5, dog.getAge());
        assertEquals("Great Dane", dog.getSpecies());
        assertEquals("Brown", dog.getColor());
    }

    @Test
    void testEquals() {
        Dog anotherDog = new Dog("Rusty", 5, "Great Dane", "Brown");
        assertEquals(dog, anotherDog);
    }
    
    @Test
    void testToString() {
    	assertEquals("Name: Rusty\nAge: 5\nSpecies: Great Dane\nColor: Brown", dog.toString());
    }

}
