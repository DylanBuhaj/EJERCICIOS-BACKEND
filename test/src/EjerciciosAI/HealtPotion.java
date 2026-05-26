package EjerciciosAI;

public class HealtPotion implements Usable {
    protected int cure;
    public HealtPotion(int cure){
        this.setCure(cure);
    }
    public void setCure(int cure){
        if(cure < 0){
          throw new IllegalArgumentException("err: la pocion de curacion debe curar");
        }
        else{
            this.cure = cure;
        }
    }
    @Override
    public void use(Campeon target){
        target.setLife(target.getLife()+cure);
        System.out.println(target+" his use healpotion");
    }
    public int getCure(){
        return cure;
    }
}
