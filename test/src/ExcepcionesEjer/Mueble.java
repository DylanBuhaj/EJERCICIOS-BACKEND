package ExcepcionesEjer;

public class Mueble {
    private double largo;
    public void setLargoTablon(double largo){
        if(largo <= 0){
            throw new IllegalArgumentException("Largo solo acepta valores positivos");
        }
        else{
            this.largo = largo;
        }
    }

}
 
