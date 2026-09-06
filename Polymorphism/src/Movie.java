public class Movie {
    private String title;

    public Movie(String title){
        this.title = title;
    }

    public void watchMovie(){
        String instanceType = this.getClass().getSimpleName();
        System.out.println(title + " is a " + instanceType + " Film");
    }

    // Factory method
    public static Movie getMovie(String type, String title){
        return switch (type.toUpperCase().charAt(0)){
                case 'A' -> new Adventure(title);
                case 'C' -> new Comedy(title);
                case 'S' -> new ScienceFiction(title);
                default ->  new Movie(title);
              };
    }
}

class Adventure extends Movie{

    public Adventure(String title){
        super(title);
    }
    @Override
    public void watchMovie(){
        super.watchMovie();
        System.out.printf(".. %s%n".repeat(3),
                "Pleasant Scene",
                "Scary Music",
                "something bad happen");
    }
    public void watchAdventure(){
        System.out.println("Watching Adventure movies! ");
    }
}


class Comedy extends Movie{

    public Comedy(String title){
        super(title);
    }

    @Override
    public void watchMovie(){
        super.watchMovie();
        System.out.printf("..%s%n".repeat(3),
                "Funny Scene",
                "Even more funnier",
                "Happy Ending");
    }

    public void watchComedy(){
        System.out.println("Wacthing comedy movies! ");
    }
}

class ScienceFiction extends Movie{

    public ScienceFiction(String title){
        super(title);
    }

    @Override
    public void watchMovie(){
        super.watchMovie();
        System.out.printf("..%s%n".repeat(3),
                "Marvelous Scene",
                "Alien spotted",
                "IronMan Kills Thones!");
    }
    public void watchScienceFiction(){
        System.out.println("Watching Science Fiction movies wooh !");
    }
}