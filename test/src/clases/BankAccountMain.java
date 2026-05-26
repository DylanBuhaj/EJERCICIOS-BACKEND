package clases;

public class BankAccountMain {
    public static void main(String[] args) {
        
        var BankAccountObject = new BankAccountObject(1000);
        BankAccountObject.ingresar(100);
        BankAccountObject.mostrarBalance();
        BankAccountObject.retiro(2000);
        BankAccountObject.mostrarBalance();





    }
}
