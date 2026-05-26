package ExcepcionesEjer;

public class Computadora {
    public void testearHardware(int temp) throws TemperaturaCriticaException{
        if(temp >= 90){
            throw new TemperaturaCriticaException("temperatura critica: ", temp);
        }
    }
}
