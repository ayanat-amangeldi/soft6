package core;

import strategies.MovementStrategy;

public class Character {
    private MovementStrategy movementStrategy;

    public Character(MovementStrategy strategy) {
        this.movementStrategy = strategy;
    }

    public void setMovementStrategy(MovementStrategy strategy) {
        this.movementStrategy = strategy;
    }

    public void performMove() {
        movementStrategy.move();
    }
}
