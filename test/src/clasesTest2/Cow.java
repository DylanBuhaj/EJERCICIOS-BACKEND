package clasesTest2;

public class Cow extends Animal {
    private String type = "Cow";
    public void makeSound(){
        System.out.println("muuuu");
    }
    @Override
    public String getType(){
        return type;
    }
}
