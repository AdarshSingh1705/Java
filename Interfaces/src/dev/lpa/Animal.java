package dev.lpa;

enum FlightStages implements Trackable {
    GROUNDED, LAUNCH, CRUISE, DATA_COLLECTION;

    @Override
    public void track(){
        if(this != GROUNDED){
            System.out.println("Monitoring " + this);
        }
    }

    public FlightStages getNextStage(){
        FlightStages[] allStages = values();
        return allStages[(ordinal() + 1) % allStages.length];
    }

}

record DrangonFly(String name, String type) implements FlightEnabled{

    @Override
    public void takeOff() {

    }

    @Override
    public void land() {

    }

    @Override
    public void fly() {

    }
}

class Satellite implements OrbitEarth{

    FlightStages stage = FlightStages.GROUNDED;

    public void achieveOrbit(){
        transition("Orbit Achieved");
    }

    @Override
    public void takeOff() {
        transition("Taking off");
    }

    @Override
    public void land() {
        transition("Landing");
    }

    @Override
    public void fly() {

        achieveOrbit();
        transition("Data Collection while Orbiting");
    }

    public void transition(String description){

        System.out.println(description);
        stage = trasition(stage);
        stage.track();
    }
}

interface OrbitEarth extends FlightEnabled{

    void achieveOrbit();

    private static void log(String description){

        var today =  new java.util.Date();
        System.out.println(today + ": " + description);
    }

    private void logstate(FlightStages stage, String description){
        description  = stage + ": " + description;
        log(description);
    }

    @Override
    default FlightStages trasition(FlightStages stage) {
        FlightStages nextStage = FlightEnabled.super.trasition(stage);
        logstate(stage, "Beginning Trasition to "+ nextStage);
        return nextStage;
    }
}

interface FlightEnabled {

    double MILES_TO_KM = 1.60934;
    double KM_TO_MILES = 0.621371;

    void takeOff();
    void land();
    void fly();

    //this is an interface extension in which we can have method body
    // commonly known as "default" using "default"
    default FlightStages trasition(FlightStages stage){
//        System.out.println("transition not implemented on "
//                + getClass().getName());
//        return null;
        FlightStages nextStage = stage.getNextStage();
        System.out.println("Transitioning from " + stage + " to " + nextStage);
        return nextStage;
    }
}

interface Trackable {

    void track();

}

public abstract class Animal {

    public abstract void move();
}


