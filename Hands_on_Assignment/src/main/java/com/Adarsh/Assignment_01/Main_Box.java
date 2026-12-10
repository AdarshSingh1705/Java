package com.Adarsh.Assignment_01;

//Create a class Box that uses a parameterized method to initialize the dimensions of a box (width, height, depth of type double). The class should have a method to return volume.
// Create an object and print the volume in main() function.

public class Main_Box {
    public static void main(String[] args) {
        Box box = new Box(4, 5, 7);
        System.out.println("Volume: " + box.volume());
    }
}

class Box {
    private double width;
    private double height;
    private double depth;

    public Box(double width, double height, double depth) {
        this.width = width;
        this.height = height;
        this.depth = depth;
    }

    public double volume() {
        return width * height * depth;
    }
}
