package clases;

public class Cliente {
    private int ageCliente;
    public boolean personaMayor;
    public Cliente(int ageCliente, boolean personaMayor){
        this.setAgeCliente(ageCliente);
        this.setPersonaMayor(personaMayor);
    }

    public boolean getPersonaMayor(){
        return personaMayor;
    }
    public void setAgeCliente(int ageCliente){
        if(ageCliente < 0){
            System.out.println("no apto");
        }
        else{
            this.ageCliente = ageCliente;
        }
    }
            public int getAgeCliente(){
            return ageCliente;
        }


    public void setPersonaMayor(boolean personaMayor){
        this.personaMayor = ageCliente >=60;
    }

}
