package MiniProyectoPractica;

public class MateriaPrimaException extends Exception {
    protected int materiaFaltante;
    public MateriaPrimaException(int materiaFaltante, String message){
        super(message);
        this.materiaFaltante = materiaFaltante;
    }
    public int getMateriaFaltante(){
        return materiaFaltante;
    }
}
