package EjerciciosAI;

import EjerciciosAI.Mueble.Enviable;

public class Escritorio extends Mueble implements Enviable{
    @Override
    public double calcularCostoEnvio(double distancia){
        double costoDeEnvio = distancia*150;
        return costoDeEnvio;
    }
    @Override
    public void obtenerMaterial(){
        System.out.println("Madera");
    }
}