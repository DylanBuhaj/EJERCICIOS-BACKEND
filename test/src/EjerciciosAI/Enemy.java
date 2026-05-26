package EjerciciosAI;

public abstract class Enemy {
    protected int life;
    protected int damage;
    public Enemy(int life, int damage){
        this.setLife(life);
        this.setDamage(damage);
    }
    public void setDamage(int damage){
          if(damage < 0){
           throw new IllegalArgumentException("err: no setear daño negativo");
        }
        else{
            this.damage = damage;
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
    public void takeDamage(Campeon attackReived){
        if (life - attackReived.getDañoTotal() > 0){
            life -= attackReived.getDañoTotal();
        }
         else{
            life = 0;
            System.out.println("VICTORY");
         }
        
    }
    public int getLife(){
        return life;
    }
}
