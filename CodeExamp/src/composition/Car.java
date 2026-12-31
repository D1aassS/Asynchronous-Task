package composition;
public class Car {
    private final Engine engine = new Engine();
    void start() {
        engine.start();
    }
}
