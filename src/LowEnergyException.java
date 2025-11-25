
public class LowEnergyException extends Exception {
    public LowEnergyException(String animalName) {
        super("Warning: " + animalName + " is too tired to make a sound!");
    }
}
