package clasesTest2;

public class Cat extends Animal {
    private String type = "Cat";
    @Override
    public void makeSound(){
        System.out.println("meow");
    }
    @Override
    public String getType(){
        return type;
    }
}
