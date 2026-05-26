package clasesTest2;

public class Circle extends Shape {
    private double rad;
    public Circle(double rad){ 
        this.rad = rad;
    }
    @Override
    public void calculateArea(){
        double area =(rad*rad)*3.1416;
        System.out.println(area);
    }
  
}
