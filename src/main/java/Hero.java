import java.util.*;
public class Hero {
    private String name;
    private int health;
    private AttackStrategy strategy;
    private List<Observer> observers = new ArrayList<>();

    public Hero(String name, int health, AttackStrategy strategy) {
        this.name = name;
        this.health = health;
        this.strategy = strategy;
    }
    public void addObserver(Observer o) { observers.add(o); }
    private void notifyObservers(String announcement) { for (Observer o : observers) o.update(announcement); }

    public boolean IsAlive() { return this.health > 0; }
    public String getName() { return name; }

    public void attack(Boss boss){
        strategy.attack(name, boss.getName());
        boss.takeDamage(20);
        notifyObservers(name + " hits 20 damage to " + boss.getName());
    }
    public void takeDamage(int dmg) {
        health -= dmg;
        if (health < 0) health = 0;
        notifyObservers(name + " is " + health + " hp left");
    }

}
