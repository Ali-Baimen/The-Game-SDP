public class Sword implements AttackStrategy {
    @Override
    public void attack(String attacker, String target) {
        System.out.println(attacker + " slashes " + target + ".");
    }
}
