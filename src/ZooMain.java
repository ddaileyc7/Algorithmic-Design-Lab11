
public class ZooMain {
    public static void main(String[] args) {
        Zoo zoo = new Zoo();

        Lion leo = new Lion("Lion Leo", 5, 60);
        Elephant ella = new Elephant("Elephant Ella", 10, 70);
        Penguin penny = new Penguin("Penguin Penny", 3, 25);

        zoo.addAnimal(leo);
        zoo.addAnimal(ella);
        zoo.addAnimal(penny);
        
        zoo.feedAllAnimals("meat");
        zoo.feedAllAnimals("plants");
        zoo.feedAllAnimals("fish");
        zoo.feedAllAnimals("vegetables");
        
        zoo.makeAllSoundsIfEnergetic();
        leo.decreaseEnergy(50);
        penny.decreaseEnergy(20);
        
        zoo.makeAllSoundsIfEnergetic();
        penny.swim();
        zoo.feedAllAnimals("vegetables");

    }
}
