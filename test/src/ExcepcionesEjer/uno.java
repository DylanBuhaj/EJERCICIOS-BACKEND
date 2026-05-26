package ExcepcionesEjer;

import java.util.Scanner;

public class uno {
    public static void main(String[] args) {
        var calcularCortes = new CalcularCortes();
        calcularCortes.calcularCortes(10, 0);
        var mueble = new Mueble();
        try{
            mueble.setLargoTablon(0);
        } 
        catch(IllegalArgumentException e){
            System.out.println("error: " +e.getMessage());
        }
    String[] materias = {"programacion","base de datos","manejo de excepciones"};
    try{
        System.out.println(materias[5]);
        String alumno = null;
        System.out.println(alumno.length());
    }
    catch(ArrayIndexOutOfBoundsException e){
        System.out.println("se pido un indice inexistente");
    }
    catch(NullPointerException e2){
        System.out.println("datos de alumno corrupto");
    }
    var mantenimiento = new MantenimientoPc();
    mantenimiento.aplicarPastaTermica();
    var conectarBaseDeDatos = new Servidor();
    try{
        conectarBaseDeDatos.conectarBaseDeDatos();
    }catch(Exception e){
        System.out.println(e.getMessage());
    }
    var inventario = new Inventario();
    try{
        inventario.descontarStock(15);
    }catch(FaltaDeStockException e){
        System.out.println(e.getMessage());
    }
    var computadora = new Computadora();
    try{
        computadora.testearHardware(95);
    }catch(TemperaturaCriticaException e){
        System.out.println("error: "+ e.getMessage());
        System.out.println("Temperatura critica: " + e.getGrados());
    }
   /* 
    try(Scanner teclado = new Scanner(System.in);){
        System.out.println("ingrese algo: ");
        System.out.println(teclado.nextLine());
        throw new RuntimeException("error generico");
    }
    catch(RuntimeException e){
        System.out.println(e.getMessage());
    }
        */
    var maquina = new Maquina();
    try{
        maquina.operar();
    }catch(FabricaException e){
        System.out.println("err: " + e.getMessage());
    }
    var pedidos = new GestorPedidos();
    pedidos.procesarPedido(2);
    System.out.println(pedidos.getStock());
    
    }
}
