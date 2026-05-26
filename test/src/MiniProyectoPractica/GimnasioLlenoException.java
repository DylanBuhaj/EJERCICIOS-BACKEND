package MiniProyectoPractica;
public class GimnasioLlenoException extends Exception{
    protected int personasAfuera;
    public GimnasioLlenoException(int personasAfuera, String message){
        super(message);
        this.personasAfuera = personasAfuera;
        
    }
    public int getPersonasAfuera(){
        return personasAfuera;
    }
}
