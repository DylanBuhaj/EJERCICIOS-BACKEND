package clases2;

public class CuentaBancaria {
    private long saldo;
    final private String titular;
    private String contraseña;
    private int numeroDeCuenta;
    public CuentaBancaria(long saldo, String titular, int numeroDeCuenta, String contraseña){
        this.setSaldo(saldo);
        this.setContraseña(contraseña);
        this.titular = titular;
        this.setNumeroDeCuenta(numeroDeCuenta);
    }
    public void setSaldo(long saldo){
        if(saldo < 0){
            System.out.println("cuenta bloqueada");
        }
        else{
            this.saldo = saldo;
        }
    }
    public void setContraseña(String contraseña){
        if (contraseña != null && !contraseña.isEmpty()){
            this.contraseña = contraseña;
        }
        else{
            System.out.println("contraseña invalida");
        }
    }
    public void setNumeroDeCuenta (int numeroDeCuenta){
        if(!(numeroDeCuenta >= 0)){
            System.out.println("error numero invalido");
        }
        else{
            this.numeroDeCuenta = numeroDeCuenta;
        }
    }
    public void depositar(int deposito, int ingreseNumeroCuenta){
        if(deposito <= 0 || ingreseNumeroCuenta != numeroDeCuenta){
            System.out.println("error");
        }
        else {
            this.saldo = saldo + deposito;
            
        }
    }
    public void pagar(int pago, String revisarContraseña){
        if (pago <= 0){
            System.out.println("transferencia invalida");
             }
        else if(pago > saldo || !revisarContraseña.equals(contraseña)){
            System.out.println("transferenica invalida");
        }
        else{
            this.saldo = saldo - pago;
        }
    }
    public void extraer(int monto, String revisarContraseña){
        if (monto <= 0){
            System.out.println("operacion invalida");
        }
        else if(monto > (saldo*0.5)){
            System.out.println("operacion invalida: monto excesivo");
        }
        else if(!revisarContraseña.equals(contraseña)){
            System.out.println("operacion invalida: contraseña incorrecta");
        }
        else {
            this.saldo = saldo - monto;
        }
    }
    public void mostrarDatosDe(int numero, String revisarContraseña){
        if (numero == numeroDeCuenta && revisarContraseña.equals(contraseña)){ 
            System.out.println("titular: "+titular+"\nsaldo: "+saldo+"\nnumero de cuenta: "+numeroDeCuenta);
        }
        else {
            System.out.println("error: cuenta no existente");
        }
    }
    public String getTitular(){
        return titular;
    }
    public int getNumeroDecuenta(){
        return numeroDeCuenta;
    }
    public long getSaldo(){
        return saldo;
    }



}
