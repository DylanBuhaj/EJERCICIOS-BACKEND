package ExcepcionesEjer;
public class MantenimientoPc {
    public void aplicarPastaTermica(){
        try{
            System.out.println("desarmando disipador");
            throw new RuntimeException("tornillo falseado");
        }
        catch(RuntimeException e){
            System.out.println("err: "+e.getMessage());
        }
        finally {
            System.out.println("cerrando gabinete");
        }
    }
}
