public class Boss {
    private String name;
    private int health = 200;
    public Boss(String name) {this.name = name;}
    public String getName() {return name;}
    public boolean IsAlive() {return health > 0;}
    public void takeDamage(int dmg) {
        health -= dmg;
        if (health < 0) health = 0;
        System.out.println(name + " HP: " + health);
    }
    public void attack(Hero hero) {
        System.out.println(name + " smashes " + hero.getName() + " for 10 hp damage");
        hero.takeDamage(10);
    }
}
