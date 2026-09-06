public class Dog extends Animal{
    private String earSharpe;
    private String tailShape;

    public  Dog(){
        super("Mutt", "Medium", 50);
    }

    public Dog(String type, double weight){
        this(type, weight, "perky", "curled");
    }

    public Dog(String type, double weight, String earSharpe, String tailShape){
        super(type, weight<15? "Small" : (weight < 35 ? "medium" : "large"), weight);
        this.earSharpe=earSharpe;
        this.tailShape = tailShape;
    }

    @Override
    public String toString() {
        return "Dog{" +
                "earSharpe='" + earSharpe + '\'' +
                ", tailShape='" + tailShape + '\'' +
                "} " + super.toString();
    }

    public void makeNoise(){
        if(type == "Wolf")
        bark();
        System.out.println();
    }

    @Override
    public void move(String speed) {
        super.move(speed);
//        System.out.println("Dogs walk, run and wag their tails");
        if(speed == "slow"){
            walk();
            wagTail();
        }else{
            run();
            bark();
        }
        System.out.println();
    }

    private void bark(){
        System.out.println("woof!");
    }
    private void run(){
        System.out.println("Dog Running! ");
    }
    private void walk(){
        System.out.println("Dog Walking! ");
    }
    private void wagTail(){
        System.out.println("Tail Wagging! ");
    }
}
