package clasesCharacter;

import java.util.ArrayList;

public class Fight {
    public static void main(String[] args) {
        var mage = new Mage(30);
        var warrior = new Warrior(15);
        var enemy = new Enemy(70);
        ArrayList<Character> tableDamage = new ArrayList<>();
        tableDamage.add(mage);
        tableDamage.add(warrior);
        
        do{
            int daño = 0;  
            for(int x = 0; x<tableDamage.size();x++){   
                daño += (tableDamage.get(x)).attack();
            }
            enemy.recibeDaño(daño);
            System.out.println(enemy.getLife());
        }while(enemy.getLife() > 0);
        
        
    }
}
