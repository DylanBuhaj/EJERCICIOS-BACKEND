package SistemaDeFichajeEsports;

public class Main {
    public static void main(String[] args) {
        var equipo = new Equipo(5);
        try{
            equipo.agregarIntegrante("faker");
            equipo.agregarIntegrante("Dylan");
            equipo.agregarIntegrante("Leon");
            equipo.agregarIntegrante("Gato");
            equipo.agregarIntegrante("GordoPuto");
            equipo.despedirIntegrante("faker");
            equipo.agregarIntegrante("Faker");
            equipo.despedirIntegrante("Leon");
            equipo.agregarIntegrante("Keria");
           
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        System.out.println(equipo.getEquipo());
    }
}
