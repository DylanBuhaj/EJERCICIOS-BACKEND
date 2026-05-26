package EjerciciosAI;

public abstract class Mueble {
    public interface Enviable {
        double calcularCostoEnvio(double distancia);
    }  
    public abstract void obtenerMaterial();
}
