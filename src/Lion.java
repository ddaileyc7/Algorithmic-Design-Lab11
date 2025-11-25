
public class Lion extends Animal {
	public Lion(String name, int age, int energyLevel) {
        super(name, age, energyLevel);
    }
    @Override
    public String makeSound() {
        return "ROAR!";
    }
    @Override
    public void feed(String foodType) throws InvalidFoodException {
        if (!foodType.equalsIgnoreCase("meat"))
            throw new InvalidFoodException(name, foodType);  
        increaseEnergy(20);
    }
}
