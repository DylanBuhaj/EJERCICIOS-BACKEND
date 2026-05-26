package clasesTest2;

public class Product {
    protected int price;
    public Product(int price){
        this.setPrice(price);
    }
    public void setPrice(int price){
        if(price < 0){
            System.out.println("err");
        }
        else{
            this.price = price;
        }
    }

    public int getPrice(){
        return price;
    }
}
