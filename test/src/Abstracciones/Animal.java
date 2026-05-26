package Abstracciones;

public abstract class Animal {
    protected String sound;
    public void setSound(String sound){
        if(sound == null || sound.isEmpty()){
            System.out.println("err");
        }
        else{
            this.sound = sound;
        }
    }
    public abstract void makeSound();
}
