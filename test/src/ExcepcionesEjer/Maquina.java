package ExcepcionesEjer;

public class Maquina  {
    public void operar() throws FabricaException{
       // throw new FallaElectricaException("corto circuito en motor");
       throw new ErrorDelPlanoException("falla en plano");
    }
}
