package Car;

import Engine.Engine;

public class Car {
    Engine engine;
    public Car(Engine engine){
        this.engine = engine;
    }
    public void start(){
        if(engine.isActive()) {
            System.out.println("Car is already working");
            return;
        }
        engine.start();
    }
    public void stop(){
        if(!engine.isActive()) {
            System.out.println("Car is already stopped");
            return;
        }
        if(engine.getSpeed() > 0){
            System.out.println("Can't stop while moving, brake first");
            return;
        }
        engine.stop();
    }
    public void accelerate(){
        if(!engine.isActive()) {
            System.out.println("Can't accelerate without starting");
            return;
        }
        int newSpeed = Math.min(engine.getSpeed()+20, 200);
        System.out.println("Accelerating....");
        while(newSpeed > engine.getSpeed())
            engine.increase();
        System.out.println(STR."Reached speed \{newSpeed}");
    }
    public void brake(){
        if(!engine.isActive()) return;
        int newSpeed = Math.max(engine.getSpeed()-20, 0);
        System.out.println("Braking....");
        while(newSpeed < engine.getSpeed())
            engine.decrease();
        System.out.println(STR."Reached speed \{newSpeed}");
    }

    public void replaceEngine(Engine newEngine){
        if(engine.isActive()) {
            System.out.println("Can't replace engine while having an active engine");
            return;
        }
        this.engine = newEngine;
    }

    public void displayStatus() {
        String status = engine.isActive() ? "Running" : "Stopped";
        System.out.println("Status:");
        System.out.println(STR."   Engine Type: \{engine.getType()}");
        System.out.println(STR."   Status: \{status}");
        System.out.println(STR."   Current Speed: \{engine.getSpeed()} km/h\n");
    }
}
