package clasesTest;

public class Account {
    protected long saldo;
    public Account(long saldo){
        this.setSaldo(saldo);
    }
    public void setSaldo(long saldo){
        if(saldo < 0){
            System.out.println("cuenta bloqueada");
        }
        else{
            this.saldo = saldo;
        }
    }
    public void depositar(int deposito){
        if(deposito <= 0){
            System.out.println("error");
        }
        else {
            this.saldo = saldo + deposito;
            
        }
    }
    public void extraer(int monto){
        if (monto <= 0){
            System.out.println("operacion invalida");
        }
        else if(monto > (saldo*0.5)){
            System.out.println("operacion invalida: monto excesivo");
        }
        
        else {
            this.saldo = saldo - monto;
        }
          }
            }

