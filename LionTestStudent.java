package assignment6;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;

import org.junit.jupiter.api.Test;

public class LionTestStudent {

	private Lion lion;

    @BeforeEach
    void setUp() {
        lion = new Lion("Kion", 7, "Grand", "Yellow");
    }

    @Test
    void testConstructor() {
        assertEquals("Kion", lion.getName());
        assertEquals(7, lion.getAge());
        assertEquals("Grand", lion.getSpecies());
        assertEquals("Yellow", lion.getColor());
    }

    @Test
    void testEquals() {
        Lion sameLion = new Lion("Kion", 7, "Grand", "Yellow");
        assertEquals(lion, sameLion);
    }
    
    @Test
    void testToString() {
    	assertEquals("Name: Kion\nAge: 7\nSpecies: Grand\nColor: Yellow", lion.toString());
    }

}
