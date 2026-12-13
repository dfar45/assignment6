package assignment6;
import java.util.ArrayList;
import java.util.List;

public class Circus {
    private List<Animal> animals;
    private List<Person> persons;
    private List<Building> buildings;


    public Circus() {
        animals = new ArrayList<>();
        persons = new ArrayList<>();
        buildings = new ArrayList<>();

    }

    public void addBuilding(Building b) {
    	buildings.add(b);
    }

    public void displayAllBuildings() {
    	for (int i = 0; i < buildings.size(); i++) {
    		System.out.println("Building "+(i+1));
    		System.out.println(buildings.get(i));
    		System.out.println();
    	}
    }
    public List<Building> getBuilding() {
    	return buildings;
    }

    public void addPerson(Person p) {
    	persons.add(p);
    }


    public void displayAllPersons() {
    	for (int i = 0; i < persons.size(); i++) {
    		System.out.println("Person "+(i+1));
    		System.out.println(persons.get(i));
    		System.out.println();
    	}
    }
    public List<Person> getPersons() {
    	return persons;
    }

    public void addAnimal(Animal a) {
    	animals.add(a);
    }

    public void displayAllAnimals() {
    	for (int i = 0; i < animals.size(); i++) {
    		System.out.println("Animal "+(i+1));
    		System.out.println(animals.get(i));
    		animals.get(i).makeSound();
    		animals.get(i).move();
    		System.out.println();
    	}
    }
    public List<Animal> getAnimals() {
    	return animals;
    }

    public void sortAnimalsByAge() {
    	int minIndex;
    	int minvalue;
    	Animal min;
    	for (int i = 0; i < (animals.size() - 1); i++) {
    		minIndex = i;
    		minvalue = animals.get(i).getAge();
    		min = animals.get(i);
    		for (int index = i + 1; index < animals.size(); index++) {
    			if (animals.get(index).getAge() < minvalue) {
    				minvalue = animals.get(index).getAge();
    				min = animals.get(index);
    				minIndex = index;
    			}
    		}
    		animals.set(minIndex, animals.get(i));
    		animals.set(i, min);
    	}
    }
    

    public void sortAnimalsByName() {
    	int minIndex;
    	String minvalue;
    	Animal min;
    	for (int i = 0; i < (animals.size() - 1); i++) {
    		minIndex = i;
    		minvalue = animals.get(i).getName();
    		min = animals.get(i);
    		for (int index = i + 1; index < animals.size(); index++) {
    			if (animals.get(index).getName().compareTo(minvalue) < 0) {
    				minvalue = animals.get(index).getName();
    				min = animals.get(index);
    				minIndex = index;
    			}
    		}
    		animals.set(minIndex, animals.get(i));
    		animals.set(i, min);
    	}
    }
    

    public void searchAnimalByName(String name) {
    	String find = new String();
    	for (int i = 0; i < animals.size(); i++) {
    		find += animals.get(i).getName()+" ";
        	
    	}
    	if (find.contains(name)) {
    		System.out.print("Name found");
    	} else {
    		System.out.print("Name not found");
    	}
    }
    

}