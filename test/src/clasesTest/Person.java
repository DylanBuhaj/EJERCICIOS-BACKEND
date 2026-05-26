package clasesTest;

public class Person {
    protected String name;
    protected int age;
    public Person (String name, int age){
        this.setName(name);
        this.setAge(age);
    }

    public void identificarPerson (){
        System.out.println("name: "+name+"\nage: "+age);
    }
    public void setName(String name){
        if (name != null && !name.isEmpty()){
            this.name = name;
        }
        else {
            System.out.println("Olvidaste ingresar el nombre imbecil");
        }
    }
    public String getName (){
        return name;
    }
    public void setAge(int age){
        if (age > 0){
            this.age = age;
        }
        else {
            System.out.println("¿Venis del futuro o te falto ir a primaria?");
        }
    }
    public int getAge (){
        return age;
    }    
}
