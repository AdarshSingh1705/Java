package Adarsh.com.Executors;

import java.util.List;
import java.util.concurrent.*;

class ColorThreadFactory implements ThreadFactory{

    private String threadName;
    private int colorValue = 1;

    public ColorThreadFactory(ThreadColor color){
        this.threadName = color.name();
    }

    public ColorThreadFactory() {
    }

    //Factory method to create a thread
    @Override
    public Thread newThread(Runnable r) {

        Thread thread = new Thread(r);
        String name = threadName;
        if(name  == null){
            name = ThreadColor.values()[colorValue].name();
        }

        if(++colorValue >(ThreadColor.values().length-1)){
            colorValue = 1;
        }
        thread.setName(name);
        return thread;
    }
}
public class Main {

    public static void main(String[] args) {
        var multiExecutor = Executors.newCachedThreadPool();
        List<Callable<Integer>> taskList = List.of(
                () -> Main.sum(1, 10, 1, "red"),
                () -> Main.sum(10, 100, 10, "blue"),
                () -> Main.sum(10, 100, 10, "green")
        );
        try {
            var results = multiExecutor.invokeAny(taskList);
//            for(var result: results){
                System.out.println(results);
//            }
        }catch (InterruptedException | ExecutionException e){
            throw new RuntimeException(e);
        }
        finally {
            multiExecutor.shutdown();
        }

    }

    public static void cachedmain(String[] args) {

        var multiExecutor = Executors.newCachedThreadPool();
        try {
            var redValue = multiExecutor.submit(
                    () -> Main.sum(1, 10, 1, "red"));
            var blueValue = multiExecutor.submit(
                    () -> Main.sum(10, 100, 10, "blue"));
            var greenValue = multiExecutor.submit(
                    () -> Main.sum(2, 20, 2, "green"));
            try{
                System.out.println(redValue.get(500, TimeUnit.SECONDS));
                System.out.println(blueValue.get(500, TimeUnit.SECONDS));
                System.out.println(greenValue.get(500, TimeUnit.SECONDS));
            }catch (Exception e){
                throw new RuntimeException(e);
            }
        }finally {
            multiExecutor.shutdown();
        }

    }
    public static void fixedmain(String[] args) {

        int count = 6;
        var multiExecutor = Executors.newFixedThreadPool(
                3, new ColorThreadFactory()
        );

        for(int i=0; i < count; i++){
            multiExecutor.execute(Main::countDown);
        }
        multiExecutor.shutdown();
    }
    public static void singlemain(String[] args) {

        var blueExcutor = Executors.newSingleThreadExecutor(
                new ColorThreadFactory(ThreadColor.ANSI_BLUE));
        blueExcutor.execute(Main::countDown);
        blueExcutor.shutdown();

        boolean isDone = false;
        try {
            isDone = blueExcutor.awaitTermination(500, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        if(isDone) {
            System.out.println("Blue is Finished, starting Yellow");
            var yellowExcutor = Executors.newSingleThreadExecutor(
                    new ColorThreadFactory(ThreadColor.ANSI_YELLOW));
            yellowExcutor.execute(Main::countDown);
            yellowExcutor.shutdown();

            try {
                isDone = yellowExcutor.awaitTermination(500, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            if(isDone) {
                System.out.println("Yellow finished, starting Red");
                var redExcutor = Executors.newSingleThreadExecutor(
                        new ColorThreadFactory(ThreadColor.ANSI_RED));
                redExcutor.execute(Main::countDown);
                redExcutor.shutdown();

                try {
                    isDone = redExcutor.awaitTermination(500,TimeUnit.MILLISECONDS);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                if(isDone){
                    System.out.println("All processes Completed");
                }
            }
        }
    }
    public static void notmain(String[] args) {

        Thread blue = new Thread(
                Main::countDown, ThreadColor.ANSI_BLUE.name());

        Thread yellow = new Thread(
                Main::countDown, ThreadColor.ANSI_YELLOW.name());

        Thread red = new Thread(
                Main::countDown, ThreadColor.ANSI_RED.name());

        blue.start();
        try {
            blue.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        yellow.start();
        try {
            yellow.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        red.start();
        try {
            red.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    private static void countDown(){

        String threadName = Thread.currentThread().getName();
        var threadColor = ThreadColor.ANSI_RESET;
        try{
            threadColor = ThreadColor.valueOf(threadName.toUpperCase());
        }catch (IllegalArgumentException ignore){
            // user may pass a bad color name, will be ignore this error;
        }

        String color = threadColor.color();
        for(int i=20; i >= 0; --i){
            System.out.println(color + " " +
                    threadName.replace("ANSI_", "") + " "+ i);
        }
    }

    private static int sum(int start, int end, int delta, String colorString){

        var threadColor = ThreadColor.ANSI_RESET;

        try{
            threadColor = ThreadColor.valueOf("ANSI_" +
                    colorString.toUpperCase());
        }catch (IllegalArgumentException ignore){
            // user may pass badd color name, will just ignore this error
        }

        String color = threadColor.color();
        int sum = 0;
        for(int i=start; i < end; i += delta){
            sum += i;
        }
        System.out.println(color + Thread.currentThread().getName() + ", "+
                colorString + " " + sum);
        return sum;
    }
}
