package EjerciciosAI;

public class FireBall extends Skill {
    protected int magicDamage;
    public FireBall(int manaCost, int magicDamage ){
        super(manaCost);
        this.setMagicDamage(magicDamage);
    }
    public void setMagicDamage(int magicDamage){
        if(magicDamage < 0){
             throw new IllegalArgumentException("err: no setear daño negativo");
        }
        else{
            this.magicDamage = magicDamage;
        }
    }
    @Override
    public void cast(Campeon caster, Enemy target){

        if(caster.getMana() < manaCost){
            System.out.println("low mana");
        }
        else{
          target.setLife(target.getLife()-magicDamage);  
          caster.setMana(caster.getMana()-manaCost);
        }
    }
    public int getMagicDamage(){
        return magicDamage;
    }
}
