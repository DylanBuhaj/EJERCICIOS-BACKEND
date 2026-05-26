package clasesCharacter;

public class Enemy {
    protected int life;
    public Enemy(int life){
       this.setLife(life); 
    }
    private void setLife(int life){
        if(life < 0){
            System.out.println("isDead");
            this.life = 0;
        }
        else {
            System.out.println("sigue vivo, se prepara para atacar");
            this.life = life;
        }
    }
    public void recibeDaño(int daño){
        if(daño < 0){
            System.out.println("err");
        }
        else {
            life -= daño;
        }
    }
    public boolean isLife(){
        if (life > 0){
            return true;
        }
        else{
            return false;
        }
    }
    public int getLife(){
        return life;
    }
}
