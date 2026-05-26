package EjerciciosAI;

public abstract class Skill {
    protected int manaCost;
    public Skill(int manaCost){
        this.setManaCost(manaCost);
    }
    public void setManaCost(int manaCost){
        if(manaCost < 0){
              throw new IllegalArgumentException("err: no se puede setear valores negativos en el mana");
        }
        else{
            this.manaCost = manaCost;
        }
    }
    public abstract void cast(Campeon caster, Enemy target);

}
