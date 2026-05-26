package EjerciciosAI;

import java.util.ArrayList;

public abstract class Campeon {
    protected Weapon equippedWeapon;
    protected int daño;
    protected int life;
    protected int mana;
    protected ArrayList<Usable> inventory;
    public Campeon(int daño, Weapon equippedWeapon, int life, int mana){
        this.inventory = new ArrayList<>();
        this.setDaño(daño);
        this.setLife(life);
        this.setMana(mana);
        this.equippedWeapon = equippedWeapon;
    }
    public void setMana(int mana){
        if(mana < 0){
            throw new IllegalArgumentException("err: no setear mana negativo");
        }
        else {
            this.mana = mana;
        }
    }
    public void setLife(int life){
        if(life < 0){
            throw new IllegalArgumentException("err: no se puede setear valores negativos en la vida");
        }
        else{
            this.life = life;
        }
    }
    public void pickUp(Usable itemPickUp){
        this.inventory.add(itemPickUp);
    }
    public void consumeItem(Usable item){
        item.use(this);
        this.inventory.remove(item);
    }
    public abstract void atack();
    public void setDaño(int daño){
        if(daño<=0){
            throw new IllegalArgumentException("err: no setear daño negativo");
        }
        else{
            this.daño = daño;
        }
    }
     public int getDañoTotal(){
         int dañoTotal = daño;
         if(equippedWeapon != null){
            dañoTotal += equippedWeapon.getPlusDamage();
         }
         return dañoTotal;
         }
    public int getDaño(){
        return daño;
    }
    public int getLife(){
        return life;
    }
    public int getMana(){
        return mana;
    }

}
