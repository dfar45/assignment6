package assignment6;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Scanner;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


public class CircusTestStudent {

	private Circus circus;

    @BeforeEach
    void setUp() {
        circus = new Circus();
    }

    @Test
    void testAddDog() {
        Dog dog = new Dog("Bella", 4, "Golden Retriever", "Tan");
        circus.addAnimal(dog);
        List<Animal> animals = circus.getAnimals();
        assertEquals(1, animals.size());
        assertTrue(animals.get(0) instanceof Dog);
        assertEquals("Bella", animals.get(0).getName());
    }
    
    @Test
    void testAddBird() {
    	Bird bird = new Bird("Span", 2, "Eagle", "White");
    	circus.addAnimal(bird);
    	List<Animal> animals = circus.getAnimals();
    	assertTrue(animals.get(0) instanceof Bird);
    	assertEquals("Span", animals.get(0).getName());
    }
    
    @Test
    void testAddAcrobat() {
    	Person p = new Acrobatic("Fred Michaels", 36, 6, "");
    	circus.addPerson(p);
    	List<Person> people = circus.getPersons();
    	assertEquals(6, people.get(0).getYearsWorked());
    }
    
    @Test
    void testAddOffice() {
    	TicketingOffice b = new TicketingOffice("Green", 13.0, 34.0);
    	circus.addBuilding(b);
    	List<Building> buildings = circus.getBuilding();
    	assertTrue(buildings.get(0) instanceof TicketingOffice);
    	assertEquals("Green", buildings.get(0).getColor());
    }
    
    @Test
    void testDisplayAnimals() {
    	Dog dog = new Dog("Bella", 3, "Golden Retriever", "Brown");
    	Bird bird = new Bird("Span", 2, "Eagle", "White");
    	circus.addAnimal(dog);
    	circus.addAnimal(bird);
    	String display = new String();
    	for (int i = 0; i < circus.getAnimals().size(); i++) {
    		display += circus.getAnimals().get(i)+"\n";
    	}
    	assertEquals(dog.toString()+"\n"+bird.toString()+"\n", display);
    }

    @Test
    void testSortAnimalsByAge() {
    	Animal a1 = new Lion("Eli", 8, "Asian", "Orange");
    	Animal a2 = new Bird("Pill", 1, "Falcon", "Brown");
    	Animal a3 = new Dog("Scruff", 5, "Shepard", "Black");
    	circus.getAnimals().add(a1);
    	circus.getAnimals().add(a2);
    	circus.getAnimals().add(a3);
    	circus.sortAnimalsByAge();
    	assertEquals(a2, circus.getAnimals().get(0));
    	assertEquals(a3, circus.getAnimals().get(1));
    	assertEquals(a1, circus.getAnimals().get(2));
    }

    @Test
    void testSortAnimalsByName() {
    	Animal a1 = new Bird("Pill", 1, "Asian", "Orange");
    	Animal a2 = new Lion("Eli", 8, "Falcon", "Brown");
    	Animal a3 = new Dog("Scruff", 5, "Shepard", "Black");
    	circus.getAnimals().add(a1);
    	circus.getAnimals().add(a2);
    	circus.getAnimals().add(a3);
    	circus.sortAnimalsByName();
    	assertEquals(a2, circus.getAnimals().get(0));
    	assertEquals(a1, circus.getAnimals().get(1));
    	assertEquals(a3, circus.getAnimals().get(2));
    }

    @Test
    void testSearchAnimalByName() {
    	Scanner input = new Scanner("Pill");
    	String search = input.next();
    	Animal a1 = new Lion("Eli", 8, "Asian", "Orange");
    	Animal a2 = new Bird("Pill", 1, "Falcon", "Brown");
    	Animal a3 = new Dog("Scruff", 5, "Shepard", "Black");
    	circus.getAnimals().add(a1);
    	circus.getAnimals().add(a2);
    	circus.getAnimals().add(a3);
    	assertEquals(search, circus.getAnimals().get(1).getName());
    	input.close();
    	String find = new String();
    	for (int i = 0; i < circus.getAnimals().size(); i++) {
    		find += circus.getAnimals().get(i).getName()+" ";
    	}
    	assertTrue(find.contains(search));
    }

     @Test
     void testAddAndDisplayTickets() {
    	DayOfWeek day = DayOfWeek.values()[2];
    	double dayDiscount = day.getDiscount();
    	double price = 17.40;
    	double customerDiscount = 0.10;
    	double seatDiscount = 0.0;
    	double seatMultiplier = 1.0;
    	int tickets = 4;
    	double discount1 = price * customerDiscount;
    	double discount2 = price * seatDiscount;
    	double discount3 = price * dayDiscount;
    	assertEquals(1.74, discount1);
    	assertEquals(0.0, discount2);
    	assertEquals(1.74, discount3);
    	double finalPrice = seatMultiplier * tickets * (price - discount1 - discount2 - discount3);
    	assertEquals("55.68", String.format("%.2f", finalPrice));
    }

}
