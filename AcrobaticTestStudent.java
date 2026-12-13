package assignment6;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class AcrobaticTestStudent {

    @Test
    public void testConstructor() {
        Acrobatic acrobatic = new Acrobatic("Mike Bell", 30, 8, "Trapeze Artist");
        assertEquals("Mike Bell", acrobatic.getName());
        assertEquals(30, acrobatic.getAge());
        assertEquals(8, acrobatic.getYearsWorked());
        assertEquals("Trapeze Artist", acrobatic.getJob());
    }

    @Test
    public void testToString() {
    	Acrobatic acrobatic = new Acrobatic("Ryan Creed", 37, 11, "Fire Breather");
        String expected = "Name: Ryan Creed\nAge: 37\nYears Worked: 11\nJob: Fire Breather";
        assertEquals(expected, acrobatic.toString());
    }

	

}
