package Abstracciones;

public class Guitar extends Playable2 implements Playable {
   @Override
    public void play(){
        System.out.println("sonido de guitarra");
    }
}
