
public class Elephant extends Animal{
    public Elephant(String name, int age, int energyLevel) {
        super(name, age, energyLevel);
    }
    @Override
    public String makeSound() {
        return "TRUMPET!";
    }
    @Override
    public void feed(String foodType) throws InvalidFoodException {
        if (!foodType.equalsIgnoreCase("plants") && 
            !foodType.equalsIgnoreCase("vegetables"))
            throw new InvalidFoodException(name, foodType);
        increaseEnergy(15);
    }
}
