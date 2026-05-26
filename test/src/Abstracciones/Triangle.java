package Abstracciones;
import Abstracciones.Shape.drawable;
public class Triangle extends Shape implements drawable {
    public void drawable(){
        System.out.println("inserte triangulo");
    }
    private double base;
    private double altura;
    public Triangle(double base, double altura){
        this.setBaseAndAltura(base,altura);
    }
    public void setBaseAndAltura(double base, double altura){
        if(base < 0 || altura < 0){
            System.out.println("err");
        }
        else{
            this.base = base;
            this.altura = altura;
        }
    }
    @Override
    public double getArea(){
        return (altura*base)/2;
    }
    
}
