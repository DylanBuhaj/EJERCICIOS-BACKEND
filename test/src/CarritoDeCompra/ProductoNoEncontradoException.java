package CarritoDeCompra;

public class ProductoNoEncontradoException extends Exception {
    protected String producto;
    public ProductoNoEncontradoException(String producto, String message){
        super(message);
        this.producto = producto;
    }
    public String getProducto(){
        return producto;
    }
}
