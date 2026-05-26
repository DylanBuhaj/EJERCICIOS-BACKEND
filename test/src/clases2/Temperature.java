package clases2;

public class Temperature {
    private double celsius;
    String fueraRango = "fuera de rango";
    public Temperature(double celsius){
        this.setCelsius(celsius);
    }
    public void setCelsius(double celsius){
        if(celsius < -100.0){
            System.out.println(fueraRango);
        }
        else if (celsius > 100.0){
            System.out.println(fueraRango);
        }
        else {
            this.celsius = celsius;
        }
    }
    public boolean esHabitable(){
        if (celsius < 42.0 && celsius >-13.0){
            System.out.println("habitable");
            return true;
        }
        else{
            System.out.println("No habitable");
            return false;
        }
    }
}
