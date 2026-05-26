package AutomatizacionDePedidos;

import java.util.ArrayList;
import java.util.stream.Collectors;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        ArrayList<Cliente> pedidos = new ArrayList<>();
        try{
            var pedido = new Cliente("Dylan Buhaj", "CABA", 400, false);
            var pedido2 = new Cliente("Sabrina Carpenter", "CABA", 700, true);
            var pedido3 = new Cliente("Dieguito Marodona", "MATANZA", 500, true);
            var pedido4 = new Cliente("Lionel Messie", "CABA",1000, true);
            var pedido5 = new Cliente("Carlitos Tevez", "MATANZA", 30, false);
            var pedido6 = new Cliente("Camila Buhaj", "CABA", 200, true);
            var pedido7 = new Cliente("Benito Camela", "MATANZA", 80, true);
            var pedido8 = new Cliente("Peter Parker", "MATANZA", 20, true);
            pedidos.add(pedido); 
            pedidos.add(pedido2);
            pedidos.add(pedido3);
            pedidos.add(pedido4);
            pedidos.add(pedido5);
            pedidos.add(pedido6);
            pedidos.add(pedido7);
            pedidos.add(pedido8);          
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        List<Cliente> clientesCABA = pedidos.stream()
                .filter(n -> n.getZonaDeEnvio().equals("CABA"))
                
                .collect(Collectors.toList());
        long vips = pedidos.stream()
                .filter(n -> n.getEstaSeñado())
                .filter(n -> n.getCosto() > 500)
                .count();
        List<String> señaPendiente = pedidos.stream()
                .filter(n -> n.getEstaSeñado() == false)
                .map(n -> n.getNombre())
                .collect(Collectors.toList());
        pedidos.stream()
                .filter(n -> n.getCosto()>800 && n.getEstaSeñado())
                .forEach(n -> System.out.println(n.getNombre()));
                
                   
         }   
}
