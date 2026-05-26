package Abstracciones;

public class Dog extends Animal {
    public Dog(String sound){
        this.setSound(sound);
    }
    @Override
    public void makeSound(){
      System.out.println(sound);
    }
}
