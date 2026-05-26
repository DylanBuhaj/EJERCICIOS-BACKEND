package EjerciciosAI;

public class PressBanca extends EjerciciosFuera {
    public PressBanca(int peso, int reps, int series){
        super(peso, reps, series);
    }
    @Override
    public int calcularVolumen(){
        return peso*reps*series;
    }
}
