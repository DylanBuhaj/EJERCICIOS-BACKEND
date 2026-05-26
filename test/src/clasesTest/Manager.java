 package clasesTest;

public class Manager extends Empleado {
    private String deparment;
    public Manager(int salario, String name, String deparment){
        super(salario, name);
        this.deparment = deparment;
    }


}