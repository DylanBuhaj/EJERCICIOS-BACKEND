package clasesTest;

public class Rectangle extends Shape {
    private double altura;
    private double lado;
    public Rectangle (double altura, double lado){
        this.setAltura(altura);
        this.setLado(lado);
    }
    public void setAltura(double altura){
        if(altura < 0){
            System.out.println("err");
        }
        else{
            this.altura = altura;
        }
    }
    public void setLado(double lado){
        if(lado < 0){
            System.out.println("err");
        }
        else{
            this.lado = lado;
        }
    }
    @Override
    public double calculateArea(){
        double area = lado*altura;
        return area;
    }
}
