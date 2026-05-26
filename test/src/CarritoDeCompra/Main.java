package CarritoDeCompra;

public class Main {
    public static void main(String[] args) {
        var carrito = new CarritoDeCompra();
        carrito.agregarProducto("amoladora");
        carrito.agregarProducto("cierra");
        carrito.agregarProducto("helado");
        try{
            carrito.removerProducto("amoladora");
            System.out.println("Producto removido del carrito con exito.");
        }catch(ProductoNoEncontradoException e){
            System.out.println(e.getMessage());
        }
        System.out.println(carrito.getProductos());
    }
}
