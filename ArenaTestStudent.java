package assignment6;

import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class ArenaTestStudent {

    private Arena arena;

    @BeforeEach
    void setUp() {
        arena = new Arena("Green", 108.0, 55.0);
    }

    @Test
    void testConstructorAndInitialValues() {
        assertEquals("Green", arena.getColor());
        assertEquals(108.0, arena.getLength(), 0.001);
        assertEquals(55.0, arena.getWidth(), 0.001);
        assertEquals("Arena", arena.getBuildingType());
    }

    @Test
	void testSetSize() {
    	arena.setSize(90.0, 46.0);
    	assertEquals(90.0, arena.getLength());
    	assertEquals(46.0, arena.getWidth());
    }

    @Test
	void testSetColor() {
    	arena.setColor("Yellow");
    	assertEquals("Yellow", arena.getColor());
    }

    @Test
	void testSetBuildingType() {
    	arena.setBuildingType("Tent");
    	assertEquals("Tent", arena.getBuildingType());
    }
      
    @Test
	void testToString() {
    	assertEquals("Color: Green\nLength: 108.0\nWidth: 55.0\nBuilding: Arena", arena.toString());
    }


}
