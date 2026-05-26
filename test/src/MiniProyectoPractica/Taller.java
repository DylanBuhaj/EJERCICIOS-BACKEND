package MiniProyectoPractica;

public class Taller {
    private int stockHierroMetro;
    private int stockEstantes;
    public Taller(int stockHierroMetro, int stockEstantes){
        this.stockEstantes = stockEstantes;
        this.stockHierroMetro = stockHierroMetro;
    }
    public void fabricarEstanteria(int cantidad) throws MateriaPrimaException{
                if(stockHierroMetro < cantidad*4){
                int faltaHierroMetro = -stockHierroMetro+cantidad*4;
                if(faltaHierroMetro > 0){
                    throw new MateriaPrimaException(faltaHierroMetro, "Hierro insuficiente. Faltan: "+ faltaHierroMetro+"metros de hierro");
                }
                }
                if(stockEstantes < cantidad*3){
                 int faltanEstantes = -stockEstantes+cantidad*3;
                if(faltanEstantes > 0){
                    throw new MateriaPrimaException(faltanEstantes, "Estantes insuficientes. Faltan: "+ faltanEstantes+" estantes");
                }                   
                }
                stockEstantes -= cantidad*3;
                stockHierroMetro -= cantidad*4;
                System.out.println("Encargo exitoso. materiales restantes: "+stockEstantes+"Estantes." + stockHierroMetro+ " metros de hierro");

    }
}
