public class Main {
    public static void main(String[] args) {
        Car car = new Car("Mercedes ANG petronas");
        runRace(car);
        Car ferrari = new GasPoweredCar("2022 Blue Ferrari 296 GTS", 15.4, 6);
        runRace(ferrari);

        Car electricCar = new ElectricCar("2022 Red Tesla Model 3", 568, 75);
        runRace(electricCar);
        Car ferrariHybrid =  new HybridCar("2022 Black Ferrari sr296 ", 16, 8, 8);
        runRace(ferrariHybrid);

    }

    public static void runRace(Car car){
        car.startEngine();
        car.drive();
    }
}
