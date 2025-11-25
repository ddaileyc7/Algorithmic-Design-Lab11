
public class Penguin extends Animal {
    public Penguin(String name, int age, int energyLevel) {
        super(name, age, energyLevel);
    }

    @Override
    public String makeSound() {
        return "SQUAWK!";
    }

    @Override
    public void feed(String foodType) throws InvalidFoodException {
        if (!foodType.equalsIgnoreCase("fish"))
            throw new InvalidFoodException(name, foodType);
        increaseEnergy(12);
    }

    public void swim() {
    	if (energyLevel < 20) {
    		System.out.println("Warning: " + name + " is too tired to make a sound!");
    		return;
    	}
        decreaseEnergy(8);
        System.out.println(name + " swims. Energy: " + energyLevel);
    }
}
