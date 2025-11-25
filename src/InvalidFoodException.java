
public class InvalidFoodException extends Exception{
	public InvalidFoodException(String animalName, String foodType) {
		super("Error: " + animalName + " cannot eat " + foodType + "!");
	}
}
