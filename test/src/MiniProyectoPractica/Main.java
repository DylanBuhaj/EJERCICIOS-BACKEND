package MiniProyectoPractica;

public class Main {
    public static void main(String[] args) {
        var taller = new Taller(3, 9);
        try{
            taller.fabricarEstanteria(3);

        }catch(MateriaPrimaException e){
            System.out.println(e.getMessage());
        }
        var gimnasio = new Gimnasio(10);
        try{
            gimnasio.ingresaGrupo(7);
            
        }catch(GimnasioLlenoException e){
            System.out.println(e.getMessage());
        }
         try{
            gimnasio.ingresaGrupo(3);
            System.out.println("Entran todos!! :D");
        }catch(GimnasioLlenoException e){
            System.out.println(e.getMessage());
        }
        System.out.println(gimnasio.getClientesAdentro());
    }
}
