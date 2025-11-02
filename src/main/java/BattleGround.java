import java.util.*;
public class BattleGround {
    public static void main(String[] args) {
        TheWatcher watcher = new TheWatcher();
        Hero Warrior = new Hero("Warrior", 100, new Sword());
        Hero Mage = new Hero("Mage", 70, new Magic());
        Hero Archer = new Hero("Archer", 80, new Bow());
        Boss Ogr = new Boss("Ogr");
        Warrior.addObserver(watcher);
        Mage.addObserver(watcher);
        Archer.addObserver(watcher);

        System.out.println("The Game beggins! Be Ready!");
        System.out.println("Hereoes VS" + Ogr.getName());

        while(Ogr.IsAlive() && (Warrior.IsAlive() || Mage.IsAlive() || Archer.IsAlive())) {
            if (Warrior.IsAlive()) Warrior.attack(Ogr);
            if (Mage.IsAlive()) Mage.attack(Ogr);
            if (Archer.IsAlive()) Archer.attack(Ogr);
        }
        System.out.println();
        if (Ogr.IsAlive()) {
            List<Hero> heroes = new ArrayList<>();
            if (Warrior.IsAlive()) heroes.add(Warrior);
            if (Mage.IsAlive()) heroes.add(Mage);
            if (Archer.IsAlive()) heroes.add(Archer);
            Hero target = heroes.get(new Random().nextInt(heroes.size()));
            Ogr.attack(target);
            System.out.println();
        }
        if (Ogr.IsAlive()) {
            System.out.println("You defeat looser");
        }
        else {
            System.out.println("Heroes won!!!!!!!!");
        }
    }
}
