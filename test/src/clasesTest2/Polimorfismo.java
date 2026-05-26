package clasesTest2;
import java.util.ArrayList;
public class Polimorfismo {
    
    public static void main(String[] args) {
        
        var dog = new Dog();
        var cow = new Cow();
        var cat = new Cat();
        ArrayList<Animal> animals = new ArrayList<>();
        animals.add(dog);
        animals.add(cat);
        animals.add(cow);
        for(int a = 0; a<animals.size();a++){
            animals.get(a).makeSound();
        }
        var circle = new Circle(5);
        var rectangle = new Rectangle(2, 4);
        ArrayList<Shape> calculateArea = new ArrayList<>();
        calculateArea.add(rectangle);
        calculateArea.add(circle);
        for(int a = 0; a<calculateArea.size();a++){
            calculateArea.get(a).calculateArea();
        }
        var printer = new Printer();
        printer.print(90);
        var truck = new Truck();
        var bycicle = new Bycicle();
        var car = new Car();
        ArrayList<Vehicle> startEngine = new ArrayList<>();
        startEngine.add(bycicle);
        startEngine.add(car);
        startEngine.add(truck);
        for(int b = 0; b < startEngine.size(); b++){
            startEngine.get(b).start();
        }
        showAnimalType(dog);
        
        var chocalte = new Chocolate(100);
        var book = new Book(50);
        var alfajor = new Alfajor(30);
        ArrayList<Product> prices = new ArrayList<>();
        prices.add(chocalte);
        prices.add(book);
        prices.add(alfajor);
        for (int z = 0; z<prices.size();z++){
            System.out.println(prices.get(z).getPrice());
        }
        }
    public static void showAnimalType(Animal animal){
        System.out.println(animal.getType());
    }   

    
}