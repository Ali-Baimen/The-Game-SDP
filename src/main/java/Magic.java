
public class Magic implements AttackStrategy {
    @Override
    public void attack(String attacker, String target) {
        System.out.println(attacker + " spells lightning bulb to " + target + ".");
    }
}
