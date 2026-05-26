package clases2;

public class Empleado {
    private long salario;
    
    public Empleado(long salario){
        this.salario = salario;
    }
    public void aumento(long aumento){
        if(aumento < 0){
            System.out.println("ingreso no valido");
        }
        else if (aumento > (salario*0.30)){
            System.out.println("ingreso no valido");
        }
        else{
            this.salario = salario + aumento;
        }
    }
    public long getSalario(){
        return salario;
    }
}
