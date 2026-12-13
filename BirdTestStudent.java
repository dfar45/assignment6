package assignment6;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

public class BirdTestStudent {

    private Bird bird;

    @BeforeEach
    void setUp() {
        bird = new Bird("Spike", 2, "Swan", "White");
    }

    @Test
    void testConstructor() {
        assertEquals("Spike", bird.getName());
        assertEquals(2, bird.getAge());
        assertEquals("Swan", bird.getSpecies());
        assertEquals("White", bird.getColor());
    }

    @Test
    void testEquals() {
        Bird sameBird = new Bird("Spike", 2, "Swan", "White");
        assertEquals(bird, sameBird);
    }

    @Test
    void testToString() {
        assertEquals("Name: Spike\nAge: 2\nSpecies: Swan\nColor: White", bird.toString());
    }


}
