package clasesTest;

public class classes {
    public static void main(String[] args) {
        
        var Vehicle = new Vehicle(10, true, 120);
        Vehicle.curb(false);
        Vehicle.acelerate(true);
        var Truck = new Truck(20, true, 80, 200);
        Truck.charge(150);
        var Studentjr = new Studentjr("Dylan", 18, 70);
        Studentjr.study(true);
        Studentjr.getGrade();
        

     }  
}
