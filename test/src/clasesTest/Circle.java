package clasesTest;

public class Circle extends Shape {
    private double radio;
    public Circle (double radio){
    this.setRadio(radio);
    }
    public void setRadio(double radio){
        if(radio < 0){
            System.out.println("err");
        }
        else{
            this.radio = radio;
        }
    }

   @Override
    public double calculateArea(){
    double area = (radio*radio)*3.1416;
    return area;
}
}



