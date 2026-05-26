package clases2;

public class clases2 {
    public static void main(String[] args) {
        var book2 = new book2("como dejar de ser imbecil", "Dylan");
        book2.portada();
        var Temperature = new Temperature(50.0);
        Temperature.esHabitable();
        var User = new User("Dylan", "1234");
        User.checkUsernameAndContraseña("Dylan", "123");
        var Empleado = new Empleado(1000);
        Empleado.aumento(400);
        var Rectangule = new Rectangule(5,10);
        Rectangule.areaAndPerimetro();
        Rectangule.setAltura(15);
        Rectangule.areaAndPerimetro();
        var Student = new Student(90);
        Student.datosStudent();
        var Car = new Car(60, true);
        Car.acelera(true);
        Car.frenando(false);
        var CuentaBancaria = new CuentaBancaria(1000,"Dylan",1234,"12345");
        CuentaBancaria.pagar(200,"1234");
        CuentaBancaria.mostrarDatosDe(1234, "12345");
        CuentaBancaria.depositar(300, 1234);
        CuentaBancaria.mostrarDatosDe(1234, "12345");
        CuentaBancaria.extraer(600, "12345");
        CuentaBancaria.mostrarDatosDe(1234,"12345");
    }   
}
