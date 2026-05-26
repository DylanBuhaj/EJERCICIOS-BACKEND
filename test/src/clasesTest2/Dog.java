package clasesTest2;

public class Dog extends Animal {
    private String type = "Dog";
     public void makeSound(){
        System.out.println("wof");
    }
    @Override
    public String getType(){
        return type;
    }
}
