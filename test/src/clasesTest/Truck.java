package clasesTest;

public class Truck extends Vehicle {
    private int capacity;
   public Truck(int speed, boolean motorIsGood, int maxSpeed, int capacity){
    super(speed, motorIsGood, maxSpeed);
    this.capacity = capacity;
   }
   public void honk(){
    System.out.println("PIIIIIIIIIIIIIIIIIIIIII");
   }
   public void charge(int charge){
    if(charge <= 0){
        System.out.println("what??");
    }
    else if(charge > capacity){
        setMotorIsGood(false);
        System.out.println("load exceeded");
    
    }
    else {
        System.out.println("truck loaded: next");
    }
   }
}
