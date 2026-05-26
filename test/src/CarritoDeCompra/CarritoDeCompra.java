package CarritoDeCompra;
import java.util.ArrayList;
public class CarritoDeCompra {
    private ArrayList<String> productos;
    public CarritoDeCompra(){
        this.productos = new ArrayList<>();
    }
    public void agregarProducto(String nombre){
        productos.add(nombre);
        System.out.println("Producto agregado con exito. Hay "+productos.size()+" productos en el carrito.");
    }
    public void removerProducto(String nombre) throws ProductoNoEncontradoException{
        if(productos.contains(nombre)){
            productos.remove(nombre);
        }
        else{
            throw new ProductoNoEncontradoException(nombre, "no se encontro "+nombre+" en el carrito");
        }
    }
    
    public ArrayList<String> getProductos(){
        return productos;
    }
}
