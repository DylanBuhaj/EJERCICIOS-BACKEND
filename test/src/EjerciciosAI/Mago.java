package EjerciciosAI;

public class Mago extends Campeon {
    
    public Mago(int daño,Weapon equippedWeapon, int life,int mana){
        super(daño, equippedWeapon, life, mana);
    }
    @Override
    public void atack(){
        System.out.println("lanza bolas de fuego");
    }
}
