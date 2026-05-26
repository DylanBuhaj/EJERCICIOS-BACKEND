package SistemaDeFichajeEsports;
import java.util.ArrayList;
public class Equipo {
    private int capacidadDeEquipo;
    private ArrayList<String> integrantes;
    public Equipo(int capacidadDeEquipo){
    this.integrantes = new ArrayList<>();
    this.capacidadDeEquipo = capacidadDeEquipo;
    }
    public void agregarIntegrante(String nombre) throws CapacidadDeEquipoSuperadaException, DebesIngresarUnNombreException, JugadorYaFichadoException{
       
      if(integrantes.size() < capacidadDeEquipo){
            if(nombre == null || nombre.isEmpty()){
             throw new DebesIngresarUnNombreException("Debes ingresar un nombre.");
            }
              nombre = nombre.toLowerCase();
              if(integrantes.contains(nombre)){
               throw new JugadorYaFichadoException(nombre, "este jugador ya pertenece a nuestro plantel.");
               }
              else{
             
             integrantes.add(nombre);
            }
        }
           else{
            throw new CapacidadDeEquipoSuperadaException("No hay cupos disponibles para: "+nombre);
        }
        
       

       
    }
    public void despedirIntegrante(String nombre) throws JugadorNoIntegrante, DebesIngresarUnNombreException{
          if(nombre == null || nombre.isEmpty()){
             throw new DebesIngresarUnNombreException("Debes ingresar un nombre.");
            }
        nombre = nombre.toLowerCase();
        if(!integrantes.contains(nombre)){
            throw new JugadorNoIntegrante("este jugador no pertenece al plantel.");
        }
        else{
            integrantes.remove(nombre);
        }
    }
    public ArrayList<String> getEquipo(){
        return integrantes;
    }
}
