package Engine;

public interface Engine {
    void start();
    void stop();
    void decrease();
    void increase();
    String getType();
    boolean isActive();
    int getSpeed();
    void setSpeed(int speed);
}
