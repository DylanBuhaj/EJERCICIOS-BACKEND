package clases2;

public class Car {
    //atributos de clase en privado para que no se puedan modificar desde a fuera sin un set   
    private int speed;
    private boolean motorFuncional;
    //funcion para pedir datos necesarios para el objeto
    public Car(int speed, boolean motorFuncional){
        this.setSpeed(speed, motorFuncional);
    }
    //set para agregar limites de velocidad y darle un valor a motorFuncional
    public void setSpeed(int speed, boolean motorFuncional){
        if (speed > 120){
            System.out.println("motor explota");
            motorFuncional = false;
            this.speed = speed;
            this.motorFuncional = motorFuncional;
        }
        else if (speed <= 120 && speed >= 0){
            motorFuncional = true;
            this.speed = speed;
            this.motorFuncional = motorFuncional;
        }
        else if(speed < 0){
            System.out.println("felicidades creaste la maquina del tiempo");
        }
    }
    //comprueba estadoDelMotor devolviendo un valor booleano
    public boolean estadoDelMotor(){
        if (!motorFuncional){
            System.out.println("exploto el motor");
            return false;
        }
        else{
            return true;
        }
    }
    //metodo/funcion que simula si el Car esta acelerando
    public void acelera(boolean acelera){      
        do{    
            speed++;
            velocidadActual(); 
            if (speed > 120){
                motorFuncional = false;
                break;
            }
               
     } while(acelera == true);

    }
    //metodo/funcion que simula si el car esta frenando
    public void frenando(boolean frenando){      
          do{  
            speed--;
            velocidadActual();
            
     } while(frenando == true && speed > 0);
     }
     //metodo para revisar velocidad actual del vehiculo y al mismo tiempo comprueba estado de motor si se pasa de velocidad
     public void velocidadActual(){
        if(motorFuncional){
            System.out.println("velocidad actual: "+speed);
        }
        else{
           estadoDelMotor();
        }
     }
}
