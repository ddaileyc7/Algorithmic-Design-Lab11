
import java.util.ArrayList;
public class Zoo {

	private ArrayList<Animal> animals = new ArrayList<>();

    public void addAnimal(Animal animal) {
        animals.add(animal);
        System.out.println("Added " + animal.getClass().getSimpleName() + " " + animal.getName());
    }

    public void feedAllAnimals(String foodType) {
        System.out.println("\nFeeding with " + foodType + "... Sucess!");
        for (Animal a : animals) {
            try {
                a.feed(foodType);
                System.out.println("Feeding " + a.getClass().getSimpleName() + " " + a.getName()
                + " with " + foodType + "... Success!" + "Energy: " + a.getEnergyLevel());
            } catch (InvalidFoodException energy) {
                System.out.println("Error: " + energy.getMessage());
            }
        }
    }

    public void makeAllSoundsIfEnergetic() {
        System.out.println("\nAnimal sounds:");
        for (Animal a : animals) {
            try {
                a.attemptMakeSound();
            } catch (LowEnergyException energy) {
                System.out.println("Error: " + energy.getMessage());
            }
        }
    }
}
