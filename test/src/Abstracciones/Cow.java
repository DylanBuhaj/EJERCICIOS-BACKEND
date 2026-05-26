package Abstracciones;

public class Cow extends Animal {
    public Cow(String sound){
        this.setSound(sound);
    }
    @Override
    public void makeSound(){
        System.out.println(sound);
    }
}
