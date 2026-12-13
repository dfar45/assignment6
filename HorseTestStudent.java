package assignment6;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class HorseTestStudent {

	private Horse horse;

	@BeforeEach
	void setUp() {
        horse = new Horse("Blake", 6, "Stallion", "White");
	}
	
    @Test
    void testConstructor() {
        assertEquals("Blake", horse.getName());
        assertEquals(6, horse.getAge());
        assertEquals("Stallion", horse.getSpecies());
        assertEquals("White", horse.getColor());
    }

    @Test
    void testEquals() {
        Horse same = new Horse("Blake", 6, "Stallion", "White");
        assertEquals(horse, same);
    }

    @Test
    void testToStringContainsAllFields() {
        String toStringOutput = horse.toString();
        assertEquals("Name: Blake\nAge: 6\nSpecies: Stallion\nColor: White", toStringOutput);
    }

}
