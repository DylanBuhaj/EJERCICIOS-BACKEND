package ExcepcionesEjer;

public class PagoRechazadoException extends RuntimeException {
    public PagoRechazadoException(String message){
        super(message);
    }
}
