package clases;

public class clases {
    public static void main(String[] args) {
        var book = new book("Nicasio", "las cronicas de una tomboy");
            book.mostrarDatos();
           
           // book.setTittle("");
            //System.out.println("El titulo es: "+book.getTittle());
        var Person = new Person("Dylan", 22);
        Person.identificarPerson();
        System.out.println(Person.getName()); 
        Person.setAge(23);
        Person.setName("Negro");
        Person.identificarPerson();
        var Product = new Product(50);
        var Cliente = new Cliente(70, true);
        if (Cliente.getPersonaMayor()){

            Product.setPrice(Product.getPrice() * 0.8);
        }
        Product.pedirPrecio();
        


        
        }

       
}
