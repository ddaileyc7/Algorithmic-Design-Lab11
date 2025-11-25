
public abstract class Animal implements Feedable {
	protected String name;
	protected int age;
	protected int energyLevel; //0 - 100
	
    public Animal(String name, int age, int energyLevel) {
        this.name = name;
        this.age = age;
        setEnergyLevel(energyLevel);
    }

    private void setEnergyLevel(int energy) {
        if (energy < 0) energy = 0;
        if (energy > 100) energy = 100;
        this.energyLevel = energy;
    }

    public String getName() {
        return name;
    }

    public int getEnergyLevel() {
        return energyLevel;
    }

    public abstract String makeSound();

    public void attemptMakeSound() throws LowEnergyException {
        if (energyLevel < 20)
            throw new LowEnergyException(name);
        System.out.println(name + " says: " + makeSound());
    }

    protected void increaseEnergy(int amount) {
        energyLevel += amount;
        if (energyLevel > 100) energyLevel = 100;
    }

    public void decreaseEnergy(int amount) {
        energyLevel -= amount;
        if (energyLevel < 0) energyLevel = 0;
    }

    @Override
    public boolean isHungry() {
        return energyLevel < 50;
    }

    @Override
    public String toString() {
        return name + " (" + energyLevel + "% energy)";
    }
}
