package EjerciciosAI;

import java.util.ArrayList;

public class main {
    public static void main(String[] args)  {  
        var healpotion = new HealtPotion(100);
        var sword = new Sword( 20);
        var cane = new Cane( 30);
        var mago = new Mago(20, cane,100, 50);
        var luchador = new Luchador(30, sword, 100, 20);
        var boss = new Boss(300,15);
        ArrayList<Campeon> listaDeDaño = new ArrayList<>();
        listaDeDaño.add(luchador);
        listaDeDaño.add(mago);
        do {
        for (Campeon campeonActual : listaDeDaño) {
                boss.takeDamage(campeonActual);
                if(boss.getLife() > 0){
                    System.out.println(boss.getLife()); 
                } 
                else {
                    break;
                }
        }
        }while(boss.getLife() > 0);
        /* 
         luchador.pickUp(healpotion);
        System.out.println(luchador.getLife());
        luchador.consumeItem(healpotion);
        System.out.println(luchador.getLife());
        */
       try{
        luchador.setDaño(-50);

       }catch(IllegalArgumentException e){
        System.out.println("error seteando daños:"+" "+ e.getMessage());
       }
       
    }
}
