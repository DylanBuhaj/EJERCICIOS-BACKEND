package EjerciciosAI;

public class Squat extends EjerciciosFuera {
    public Squat(int peso, int reps, int series){
        super(peso, reps, series);
    }
    @Override
    public int calcularVolumen(){
        return peso*reps*series;
    }
}
