package ExcepcionesEjer;

public class Inventario {
    public int inventario = 10;
    public void descontarStock(int descontarStock) throws FaltaDeStockException{
        if(descontarStock < 0){
            throw new IllegalArgumentException("err: no se puede descontar negativo");
        }
        else if(descontarStock > inventario){
            throw new FaltaDeStockException("Insuficiente stock");
        }
        else{
            this.inventario = inventario - descontarStock;
        }
    }   
}
