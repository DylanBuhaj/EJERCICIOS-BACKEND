package EjerciciosAI;

public abstract class Weapon {
    private int plusDamage;
    public Weapon(int plusDamage){
        this.setPlusDamage(plusDamage);
    }
        public void setPlusDamage(int plusDamage){
        if(plusDamage <= 0){
            System.out.println("err");
        }
        else{
            this.plusDamage = plusDamage;
        }
    }
      public int getPlusDamage(){
        return plusDamage;
    }
}
