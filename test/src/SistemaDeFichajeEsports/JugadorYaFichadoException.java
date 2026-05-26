package SistemaDeFichajeEsports;

public class JugadorYaFichadoException extends Exception {
    protected String nombre;
    public JugadorYaFichadoException(String nombre, String message){
        super(message);
        this.nombre = nombre;
    }
}
