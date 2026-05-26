package ExcepcionesEjer;

public class GestorPedidos {
    private int stockMateriales = 10;
    private boolean productoEnsamblado = false;
    
    
    public void procesarPedido(int productosPedidos){
       try{
        stockMateriales -= productosPedidos;
        productoEnsamblado = true;
        throw new PagoRechazadoException("fondos insuficientes");
        }catch ( PagoRechazadoException e){
            stockMateriales += productosPedidos;
            productoEnsamblado = false;
            System.out.println("restauracion completa debido a: " + e.getMessage());
            throw e;
        }
    }
    public int getStock(){
        return stockMateriales;
    }
    public boolean getIsProductoEnsamblado(){

        return productoEnsamblado;
    }


}   
