package clases;

public class BankAccountObject {
    private long balance;
   
  
    public BankAccountObject (long balance){
        this.balance = balance;
    }
    public void mostrarBalance(){
        System.out.println("Estado de cuenta: "+balance);
    }
    public void ingresar(long ingresar){
        if(ingresar <= 0){
            System.out.println("monto invalido");
        }
        else {      
        this.balance = balance+ingresar;
        }  
    }
    public void retiro(long retiro){
        if (retiro > balance){
            System.out.println("operacion no valida");
        }
        else {
             this.balance = balance - retiro;
        } 
           
    }

    public long getBalance(){
        return balance;
    }


}
