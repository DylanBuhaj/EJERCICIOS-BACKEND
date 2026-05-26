package Abstracciones;

import Abstracciones.Shape.drawable;

public class Circle extends Shape implements drawable{
    @Override
    public void drawable(){
        System.out.println("O");
    }
    private double rad;
    public Circle(double rad){
        this.setRad(rad);
    }
    public void setRad(double rad){
        if(rad<0){
            System.out.println("err");
        }
        else{
            this.rad = rad;
        }
    }
    @Override
    public double getArea(){
        return (rad*rad)*Math.PI;
    }
}
