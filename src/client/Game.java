package client;

import core.Character;
import strategies.*;

public class Game {
    public static void main(String[] args) {
        Character hero = new Character(new WalkStrategy());
        hero.performMove(); // Output: Character is walking...

        hero.setMovementStrategy(new FlyStrategy());
        hero.performMove(); // Output: Character is flying...

        hero.setMovementStrategy(new CrawlStrategy());
        hero.performMove(); // Output: Character is crawling...
    }
}
