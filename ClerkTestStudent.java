package assignment6;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class ClerkTestStudent {

	@Test
    public void testConstructor() {
        Clerk clerk = new Clerk("John Brown", 35, 10, "Office Manager");
        assertEquals("John Brown", clerk.getName());
        assertEquals(35, clerk.getAge());
        assertEquals(10, clerk.getYearsWorked());
        assertEquals("Office Manager", clerk.getJob());
    }

    @Test
    public void testToString() {
        Clerk clerk = new Clerk("Peter Harrison", 31, 4, "Cashier");
        String expected = "Name: Peter Harrison\nAge: 31\nYears Worked: 4\nJob: Cashier";
        assertEquals(expected, clerk.toString());
    }


}
