import Car.Car;
import Car.CarFactory;

public class Main {

    public static void main(String[] args) {
        testBasicFlow(CarFactory.createGasolineCar(), "Gasoline");
        testBasicFlow(CarFactory.createElectricCar(), "Electric");
        testHybridBehavior();
        testEngineReplacement();
        testErrors();
    }

    // ========= COMMON FLOW =========
    private static void testBasicFlow(Car car, String type) {
        section("BASIC FLOW - " + type);

        car.start();
        car.accelerate(); // 20
        car.accelerate(); // 40
        car.accelerate(); // 60
        car.brake();      // 40

        car.displayStatus();

        car.brake(); // 20
        car.brake(); // 0
        car.stop();
    }

    // ========= HYBRID =========
    private static void testHybridBehavior() {
        section("HYBRID ENGINE SWITCHING");

        Car car = CarFactory.createHybridCar();

        car.start();

        // below 50 -> electric
        car.accelerate(); // 20
        car.accelerate(); // 40
        // over 50 -> gas
        car.accelerate(); // 60
        // back below 50 -> electric
        car.brake(); // 40
        car.displayStatus();
        car.brake();
        car.brake();
        car.stop();
    }

    // ========= REPLACEMENT =========
    private static void testEngineReplacement() {
        section("ENGINE REPLACEMENT");
        Car car = CarFactory.createGasolineCar();
        car.start();
        car.accelerate(); // 20
        car.stop(); // can't stop while moving
        car.brake(); // 0
        car.stop(); // car stopped


        CarFactory.replaceWithElectricEngine(car);

        car.start();
        car.accelerate(); // 20
        car.brake(); // 0
        car.stop(); // car stopped

        CarFactory.replaceWithHybridEngine(car);

        car.start();
        car.accelerate();
        car.accelerate();
        car.brake();
        car.brake();
        car.stop();
    }

    // ========= ERRORS =========
    private static void testErrors() {
        section("ERROR HANDLING");

        Car car = CarFactory.createGasolineCar();

        car.accelerate(); // not started
        car.stop(); // not started

        car.start();
        car.start(); // already started

        car.accelerate();
        car.stop();  // can't stop while moving

        car.brake();
        car.stop();

        CarFactory.replaceWithElectricEngine(car); // valid now
    }

    private static void section(String title) {
        System.out.println(STR."\n--- \{title} ---");
    }
}