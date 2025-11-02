public class Bow implements AttackStrategy {
    @Override
    public void attack(String attacker, String target){
        System.out.println(attacker + " shoots arrows at " + target + ".");
    }
}
