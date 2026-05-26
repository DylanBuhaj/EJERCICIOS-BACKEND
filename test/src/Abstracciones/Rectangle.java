package Abstracciones;
import Abstracciones.Shape.drawable;
public class Rectangle extends Shape implements drawable{
    public void drawable(){
        System.out.println("DibujaRectangle");
    }
    private double lado;
    private double altura;
    public Rectangle(double lado, double altura){
        this.setLadoAndAltura(lado, altura);
    }
    public void setLadoAndAltura(double lado, double altura){
        if(lado < 0 || altura < 0){
            System.out.println("err");
        }
        else {
            this.lado = lado;
            this.altura = altura;
        }

    }
    @Override
    public double getArea(){
        return altura*lado;
    }
}
