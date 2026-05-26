package clasesTest;

public class Animal {
  protected String sound;
  public Animal(String sound){
    this.setSound(sound);
  }
  public void setSound(String sound){
    if(sound == null || sound.isEmpty()){
      System.out.println("err");
    }
    else{
      this.sound = sound;
    }
  }
  public void makeSound(){
    System.out.println(getSound());
  }
  public String getSound(){
    return sound;
  }



}
