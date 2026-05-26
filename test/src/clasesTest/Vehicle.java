package clasesTest;

public class Vehicle {
    protected int speed;
    protected boolean motorIsGood;
    protected int maxSpeed;
    public Vehicle(int speed, boolean motorIsGood, int maxSpeed){
        this.maxSpeed = maxSpeed;
        this.setMotorIsGood(motorIsGood);
        this.setSpeed(speed);
     

    }   
    public void setSpeed(int speed){
        if (speed < 0){
            System.out.println("err: invalid value");
        }
        else if (speed > getMaxSpeed()){
            this.speed = speed; 
            System.out.println("¡¡¡¡EXPLOSION!!!!");
            setMotorIsGood(false);
        }
        else if (speed == 0 || !motorIsGood){
            this.speed = speed;
            System.out.println("the vehicle is not moving");
        }
        else if (motorIsGood){
            this.speed = speed;
            System.out.println("speed: "+speed);
        }
    }
    public void setMotorIsGood(boolean motorIsGood){
            this.motorIsGood = motorIsGood;  
            if(!motorIsGood){
                curb(true);
            }  

    }
    public void curb(boolean braking){
        if (braking){
            do{
                speed--;
                System.out.println("speed: "+speed);
            } while(speed > 0);
        }
    }
    public void acelerate(boolean speedUp){
          if (speedUp){
            do{
                speed++;
                System.out.println("speed: "+speed);
                setSpeed(speed);
            } while(motorIsGood);
        }
    }
    public void move(boolean movement){
        if(speed > 0){
            movement = true;
        }

    }
    public int getSpeed(){
        return speed;
    }
    public int getMaxSpeed(){
        return maxSpeed;
    }
    public boolean getMotorIsGood(){
        return motorIsGood;
    }
}
