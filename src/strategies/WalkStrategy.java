package strategies;

public class WalkStrategy implements MovementStrategy {
    @Override
    public void move() {
        System.out.println("Character is walking...");
    }
}
