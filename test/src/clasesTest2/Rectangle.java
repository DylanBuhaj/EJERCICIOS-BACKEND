package clasesTest2;

public class Rectangle extends Shape {
    private double lado;
    private double altura;
    public Rectangle(double lado, double altura){
        this.setParametros(lado, altura);
    }
    public void setParametros(double lado, double altura){
        if(lado < 0 || altura < 0){
            System.out.println("err");
        }
        else {
            this.lado = lado;
            this.altura = altura;
        }
    }
    public void calculateArea(){
        double area = lado*altura;
        System.out.println(area);
    }
}
