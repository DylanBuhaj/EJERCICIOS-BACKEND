package clases;

public class Product {
    private double price;
    public Product(double price){
        this.setPrice(price);
    }
    public void pedirPrecio(){
        System.out.println("Esto vale: "+price);
    }
    public void setPrice(double price){
        if (price < 0){
            System.out.println("¿Acaso te estoy compranyo yo?");
        }
        else{
            this.price = price;
        }
    }
    public double getPrice(){
        return price;
    }

}
