package Car;

import Engine.Engine;
import Engine.EngineType;
import Engine.GasEngine;
import Engine.ElectricEngine;
import Engine.HybridEngine;

public class CarFactory {
    public static Car createCar(EngineType engineType){
        Engine engine = switch (engineType) {
            case GAS -> new GasEngine();
            case ELECTRIC -> new ElectricEngine();
            case HYBRID -> new HybridEngine();
            default -> throw new Error("Invalid engine type");
        };
        return new Car(engine);
    }

    public static Car createGasolineCar(){
        return createCar(EngineType.GAS);
    }
    public static Car createElectricCar(){
        return createCar(EngineType.ELECTRIC);
    }
    public static Car createHybridCar(){
        return createCar(EngineType.HYBRID);
    }
    public static void replaceEngine(Car car, EngineType newEngineType){
        Engine engine = switch (newEngineType) {
            case GAS -> new GasEngine();
            case ELECTRIC -> new ElectricEngine();
            case HYBRID -> new HybridEngine();
            default -> throw new Error("Invalid engine type");
        };
        car.replaceEngine(engine);
    }

    public static void replaceWithGasEngine(Car car){
        replaceEngine(car, EngineType.GAS);
    }
    public static void replaceWithElectricEngine(Car car){
        replaceEngine(car, EngineType.ELECTRIC);
    }
    public static void replaceWithHybridEngine(Car car){
        replaceEngine(car, EngineType.HYBRID);
    }
}
