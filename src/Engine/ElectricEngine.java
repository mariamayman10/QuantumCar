package Engine;

public class ElectricEngine implements Engine {
    private int speed;
    private boolean active;

    public ElectricEngine(){
        speed = 0;
        active = false;
    }

    @Override
    public void start() {
        speed = 0;
        active = true;
        System.out.println("Electric Engine Started");
    }

    @Override
    public void stop() {
        speed = 0;
        active = false;
        System.out.println("Electric Engine Stopped");
    }

    @Override
    public void decrease() {
        if(active && speed > 0) {
            speed--;
            System.out.println(STR."Electric Engine's speed decreased to \{speed}");
        }
    }

    @Override
    public void increase() {
        if(active && speed < 200) {
            speed++;
            System.out.println(STR."Electric Engine's speed increased to \{speed}");
        }
    }

    @Override
    public String getType() {
        return "Electric Engine";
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
