package dev.lpa;

interface as{
    void m1();
}

class test{
    public void show(int x){
        System.out.println("Hello world");
    }
}

public class Demo {

    public static void main(String[] args) {

        final test t = new test(); // effectively final
        as a = () -> {
            t.show(0); // call show on t
        };
        a.m1();

        // more consice
        as ia = () -> new test().show(4);
        ia.m1();
    }

}
