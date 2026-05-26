package MiniProyectoPractica;

public class Gimnasio {
    protected int capacidadClientes;
    protected int clientesAdentro = 0;
    public Gimnasio(int capacidadClientes){
        this.capacidadClientes = capacidadClientes;
    }
    public void ingresaGrupo(int cantidadIngresando) throws GimnasioLlenoException{
        
        if(cantidadIngresando <= capacidadClientes-clientesAdentro){
            clientesAdentro += cantidadIngresando;
            
        }
        else {
            int clientesAfuera = clientesAdentro+cantidadIngresando-capacidadClientes;
            clientesAdentro += cantidadIngresando - clientesAfuera;
            throw new GimnasioLlenoException(clientesAfuera, "Capacidad de aforo superada: "+clientesAfuera+" clientes que no entraron");
        }
    }
    public int getClientesAdentro(){
        return clientesAdentro;
    }
}
