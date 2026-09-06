public class Car {
    private String description;

    public Car(String description){
        this.description = description;
    }

    public void startEngine(){
        System.out.println("Engine has been started");
    }

    protected void runEngine(){
        System.out.println("Engine is running");
    }

    public void drive(){
        System.out.println("Car -> driving type is "+ getClass().getSimpleName());
        runEngine();
    }
}

class GasPoweredCar extends Car{
    private double avgKmPerLitre;
    private int cyclinders = 6;

    public GasPoweredCar(String description){
        super(description);
    }

    public GasPoweredCar(String description, double avgKmPerLitre, int cyclinders) {
        super(description);
        this.avgKmPerLitre = avgKmPerLitre;
        this.cyclinders = cyclinders;
    }

    @Override
    public void startEngine() {
        System.out.printf("Gas -> All %d cyclinders are fird up, Ready! %n", cyclinders);
    }

    @Override
    protected void runEngine() {
        System.out.printf("Gas -> usages exceed the average %.2f %n", avgKmPerLitre);
    }

}

class ElectricCar extends Car {
    private double avgKmPerCharge;
    private int batterySize;

    public ElectricCar(String description) {
        super(description);
    }
    public ElectricCar(String description, double avgKmPerCharge, int batterySize){
        super(description);
        this.avgKmPerCharge  = avgKmPerCharge;
        this.batterySize = batterySize;
    }

    @Override
    public void startEngine() {
        System.out.printf("EBEV -> switch %d KWH batter on, Ready! %n", batterySize);
    }

    @Override
    protected void runEngine() {
        System.out.printf("BEV -> usages under the average: %.2f %n", avgKmPerCharge);

    }
}

class HybridCar extends Car{
    private double avgKmPerLitre;
    private int batterSize;
    int cyclinders = 6;

    public HybridCar(String description){
        super(description);
    }

    public HybridCar(String description, double avgKmPerLitre, int batterSize, int cyclinders) {
        super(description);
        this.avgKmPerLitre = avgKmPerLitre;
        this.batterSize = batterSize;
        this.cyclinders = cyclinders;
    }

    @Override
    public void startEngine() {
        System.out.printf("Hybrid -> %d cyclinder are fired up .%n", cyclinders);
    }

    @Override
    protected void runEngine() {
        System.out.printf("Hybrid -> usage below average: %.2f %n", avgKmPerLitre);
    }
}