package EjerciciosAI;

public abstract class EjerciciosFuera {
    protected int peso;
    protected int reps;
    protected int series;
    public EjerciciosFuera(int peso, int reps, int series){
        this.setPesoAndRepsAndSeries(peso, reps, series);
    }
    public void setPesoAndRepsAndSeries(int peso, int reps, int series){
        if(peso < 0||reps<0||series<0){
            System.out.println("err");
        }
        else{
            this.peso = peso;
            this.reps = reps;
            this.series = series;
        }
    }
    public abstract int calcularVolumen();
}
