package ExcepcionesEjer;

public class CalcularCortes {

    public void calcularCortes(double largo, double partes){
        try{
            if(partes == 0){
                throw new ArithmeticException("no se puede divir por 0");
            }
            double cortes = largo/partes;
            System.out.println("debes cortar en partes iguales de: "+ cortes);
        }
        catch(Exception e){
            System.out.println("error: "+ e.getMessage());
        }
    }
}
