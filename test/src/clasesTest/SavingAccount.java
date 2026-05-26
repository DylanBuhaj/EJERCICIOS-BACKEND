package clasesTest;

public class SavingAccount extends Account{
    private int interes;
    public SavingAccount(long saldo, int interes){
        super(saldo);
        this.setInteres(interes);
    }
    public void setInteres(int interes){
        if (interes < 0) {
            System.out.println("err");
        }
        else if(interes > 100){
            System.out.println("err"); 
        }
        else{
            this.interes = interes;
        }
    }

    public void addInteres(int addInteres){
        if((interes+addInteres) < 0){
            System.out.println("err");
        }
        else if((interes+addInteres) > 100){
            System.out.println("err");
        }
        else{
            interes += addInteres;
        }
    }
    public void getDates(){
        System.out.println("saldo " +getSaldo());
        System.out.println("interes: "+getInteres());
    }
    public long getSaldo(){
        return saldo;
    }
    public int getInteres(){
        return interes;
    }
}
