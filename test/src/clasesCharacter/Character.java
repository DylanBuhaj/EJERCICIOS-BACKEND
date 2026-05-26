package clasesCharacter;

public class Character {
    protected int attack;
    public Character(int attack){
        this.setAttack(attack);
    }
    public void setAttack(int attack){
        if(attack<0){
            System.out.println("err");
        }
        else{
            this.attack = attack;
        }
    }
    public int attack(){
        return attack;
    }
}
