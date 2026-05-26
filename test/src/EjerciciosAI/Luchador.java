package EjerciciosAI;



public class Luchador extends Campeon {

    public Luchador(int daño, Weapon equippedWeapon, int life, int mana){
        super(daño, equippedWeapon, life, mana);
    }
    @Override
    public void atack(){
        System.out.println("lanza una rafaga de puñetazos");
    }
}
