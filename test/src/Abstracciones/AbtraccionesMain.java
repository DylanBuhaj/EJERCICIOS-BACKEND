package Abstracciones;

import java.util.ArrayList;

public class AbtraccionesMain {
    public static void main(String[] args) {
        var circle = new Circle(10);
        System.out.println(circle.getArea());
        var rectangle = new Rectangle(10, 5);
        System.out.println(rectangle.getArea());    
        var piano = new Piano();
        var guitar = new Guitar();
        guitar.play();
        piano.play();
        var cow = new Cow("muu");
        var dog = new Dog("wof");
        ArrayList<Animal> sound = new ArrayList<>();
        sound.add(dog);
        sound.add(cow);
        for(Animal a: sound){
            a.makeSound();
        }
    }
}