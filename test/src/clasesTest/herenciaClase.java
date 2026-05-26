package clasesTest;

import java.util.ArrayList;

public class herenciaClase {
    public static void main(String[] args) {
        var manager = new Manager(100, "Boak", "rrhs");
        System.out.println(manager.getSalario());
        var Circle = new Circle(10);
        System.out.println(Circle.calculateArea());
        var Eagle = new Eagle();
        Eagle.fly();
        var SavingAccount = new SavingAccount(100, 0);
        SavingAccount.getDates();
        SavingAccount.addInteres(100);
        SavingAccount.getDates();
        //SavingAccount.addInteres(100);
        var cat = new Cat("miau");
        var dog = new Dog("wof");
        ArrayList<Animal> animalSound = new ArrayList<>();
        animalSound.add(cat);
        animalSound.add(dog);
        for(int a = 0; a < animalSound.size(); a++){
            animalSound.get(a).makeSound();
        }
    }
}   