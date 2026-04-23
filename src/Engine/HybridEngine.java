package Engine;
public class HybridEngine implements Engine {
    private final ElectricEngine electricEngine;
    private final GasEngine gasEngine;
    private int speed;

    public HybridEngine(){
        electricEngine = new ElectricEngine();
        gasEngine = new GasEngine();
        speed = 0;
    }
    @Override
    public void start() {
        speed = 0;
        electricEngine.start();
        System.out.println("Hybrid Engine Started with Electric engine in control");
    }

    @Override
    public void stop() {
        speed = 0;
        getActiveEngine().stop();
        System.out.println("Hybrid Engine Stopped");
    }

    @Override
    public void decrease() {
        if(!isActive() || speed == 0) return;
        getActiveEngine().decrease();
        speed = getActiveEngine().getSpeed();
        if(speed < 50 && gasEngine.isActive()){
            switchEngine();
        }
    }

    @Override
    public void increase() {
        if(!isActive() || speed >= 200) return;
        getActiveEngine().increase();
        speed = getActiveEngine().getSpeed();
        if(speed >= 50 && electricEngine.isActive()){
            switchEngine();
        }
    }

    @Override
    public String getType() {
        return "Hybrid Engine";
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
        return electricEngine.isActive() || gasEngine.isActive();
    }

    private Engine getActiveEngine(){
        if(electricEngine.isActive())
            return electricEngine;
        return gasEngine;
    }

    private void switchEngine(){
        int currentSpeed = getActiveEngine().getSpeed();
        if(electricEngine.isActive()){
            electricEngine.stop();
            gasEngine.start();
            System.out.println("Hybrid Engine's switched to Gas Engine");
        }
        else{
            gasEngine.stop();
            electricEngine.start();
            System.out.println("Hybrid Engine's switched to Electric Engine");
        }
        getActiveEngine().setSpeed(currentSpeed);
    }
}
