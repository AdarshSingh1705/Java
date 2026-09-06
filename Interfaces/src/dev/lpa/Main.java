package dev.lpa;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        Bird bird = new Bird();
        Animal animal = bird;
        FlightEnabled flier = bird;
        Trackable tracked = bird;

        animal.move();

//        flier.takeOff();
//        flier.land();
//        flier.fly();
//        tracked.track();
        inFlight(flier);
        inFlight(new Jet());

        Trackable truck = new Truck();
        truck.track();

        ArrayList<FlightEnabled> fliers = new ArrayList<>();
        fliers.add(bird);

        List<FlightEnabled> betterFliers = new ArrayList<>();
        betterFliers.add(bird);

        triggerFliers(fliers);
        flyFliers(fliers);
        landFliers(fliers);

//        triggerFliers(betterFliers);
//        flyFliers(betterFliers);
//        landFliers(betterFliers);

    }

    private static void inFlight(FlightEnabled flier){

        flier.takeOff();
        flier.fly();
        if(flier instanceof Trackable tracked){
            tracked.track();
        }
        flier.land();
    }

    private static void triggerFliers(ArrayList<FlightEnabled> fliers){

        for(var flier : fliers){
            flier.fly();
        }
    }

    private static void flyFliers(ArrayList<FlightEnabled> fliers){

        for(var flier : fliers){
            flier.land();
        }
    }

    private static void landFliers(ArrayList<FlightEnabled> fliers){

        for(var flier : fliers){
            flier.land();
        }
    }

}
