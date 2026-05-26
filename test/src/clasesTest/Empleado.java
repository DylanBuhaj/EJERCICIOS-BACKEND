package clasesTest;

public class Empleado {
    protected int salario;
    protected String name;
    public Empleado(int salario, String name){
        this.salario = salario;
        this.name = name;
    }
    public void aumento(int aumento){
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
    public int getSalario(){
        return salario;
    }
}
