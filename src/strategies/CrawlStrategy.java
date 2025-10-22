package strategies;

public class CrawlStrategy implements MovementStrategy {
    @Override
    public void move() {
        System.out.println("Character is crawling...");
    }
}
