package ExcepcionesEjer;

public class TemperaturaCriticaException extends Exception{
    private int gradosCriticos;
    public TemperaturaCriticaException(String message, int gradosCriticos){
        super(message);
        this.gradosCriticos = gradosCriticos;
    }
    public int getGrados(){
        return gradosCriticos;
    }
}
