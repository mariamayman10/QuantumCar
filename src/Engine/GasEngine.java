package Engine;

public class GasEngine implements Engine {
    private int speed;
    private boolean active;

    public GasEngine(){
        speed = 0;
        active = false;
    }

    @Override
    public void start() {
        speed = 0;
        active = true;
        System.out.println("Gas Engine Started");
    }

    @Override
    public void stop() {
        speed = 0;
        active = false;
        System.out.println("Gas Engine Stopped");
    }

    @Override
    public void decrease() {
        if(active && speed > 0) {
            speed--;
            System.out.println(STR."Gas Engine's speed decreased to \{speed}");
        }
    }

    @Override
    public void increase() {
        if(active && speed < 200) {
            speed++;
            System.out.println(STR."Gas Engine's speed decreased to \{speed}");
        }
    }

    @Override
    public String getType() {
        return "Gasoline Engine";
    }

    @Override
    public int getSpeed() {
        return speed;
    }

    @Override
    public void setSpeed(int speed) {
        if(speed < 0)
            this.speed = 0;
        else this.speed = Math.min(speed, 200);
    }

    @Override
    public boolean isActive() {
        return active;
    }
}
