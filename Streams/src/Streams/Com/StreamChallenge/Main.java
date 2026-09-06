package Streams.Com.StreamChallenge;

import java.util.Arrays;
import java.util.Random;
import java.util.stream.Stream;

public class Main {

    static int counter = 0;
    public static void main(String[] args) {

        int seed = 1;
        var streamB = Stream.iterate(seed, i -> i <= 15, i -> i+1)
                .map(i -> "B" + i);
        seed += 15;
        var streamI  = Stream.iterate(seed, i -> i + 1)
                .limit(15)
                .map(i -> "I" + i);

        seed +=15;
        String[] oLables = new String[15];
        int nSeed = seed;
        Arrays.setAll(oLables, i -> "N" + (nSeed + i));
        var streamN = Arrays.stream(oLables);

        seed += 15;
        var streamG  =  Stream.iterate(seed, i -> i + 1)
                        .limit(15)
                                .map(i -> "G" + i);


        // this is another method using generate but u should avoid this type of use of generate
        // because of side effect it creates.
        seed += 15;
        int rSeed = seed;
        var streamO = Stream.generate(Main::getCounter)
                        .limit(15)
                                .map(i -> "O" + (rSeed + i));


        var streamBI  = Stream.concat(streamB, streamI);
        var streamNG = Stream.concat(streamN, streamG);
        var streamBING = Stream.concat(streamBI, streamNG);
        Stream.concat(streamBING, streamO)
                        .forEach(System.out::println);

        System.out.println("-----------------------------------------------");

        // This is the another method of using generate
        Stream.generate(() -> new Random().nextInt(rSeed, rSeed + 15))
                .distinct()
                .limit(15)
                .map(i -> "O" + i)
                .sorted()
                .forEach(System.out::println);

    }

    private static int getCounter(){
        return counter++;
    }
}
