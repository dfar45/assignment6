package assignment6;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

public class TicketingOfficeTestStudent {

	private TicketingOffice office;

    @BeforeEach
	void setUp() {
    	office = new TicketingOffice("Grey", 20.0, 12.0);
    }

    @Test
	void testConstructor() {
    	assertEquals("Grey", office.getColor());
    	assertEquals(20.0, office.getLength(), 0.001);
    	assertEquals(12.0, office.getWidth(), 0.001);
    	assertEquals("Ticketing Office", office.getBuildingType());
    }
    
    @Test
	void testSetSize() {
    	office.setSize(23.2, 13.6);
    	assertEquals(23.2, office.getLength());
    	assertEquals(13.6, office.getWidth());
    }
    
	@Test
	void testSetColor() {
		office.setColor("Purple");
		assertEquals("Purple", office.getColor());
	}
     
    @Test
	void testSetBuildingType() {
    	office.setBuildingType("Booth");
    	assertEquals("Booth", office.getBuildingType());
    }
         
    @Test
	void testToString()	{
    	assertEquals("Color: Grey\nLength: 20.0\nWidth: 12.0\nBuilding: Ticketing Office", office.toString());
    }
       
}
