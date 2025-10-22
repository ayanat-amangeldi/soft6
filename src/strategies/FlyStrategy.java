package strategies;

public class FlyStrategy implements MovementStrategy {
    @Override
    public void move() {
        System.out.println("Character is flying...");
    }
}
