import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Movie theMovie = new Movie("Star Wars");
        Movie theMovieA = new Adventure("Jumanji");
        Movie theMovieC = new Comedy("GoalMall Again");
        Movie theMovieS = new ScienceFiction("Avengers End Game");
        theMovie.watchMovie();
        theMovieA.watchMovie();
        theMovieC.watchMovie();
        theMovieS.watchMovie();

        Adventure movie = new Adventure("GoalMall Again");
        movie.watchMovie();

//         Factory method
//         this is good encapsulation because this will work well and for
//         every subClasses which has been created;

        Movie movie2 = Movie.getMovie("Comedy", "Jumanji");
        movie2.watchMovie();

        Scanner s = new Scanner(System.in);

        System.out.println("Enter type (A for Adventure, C for comedy," +
                "S for Science Fiction, Q for Quit");
        while(true){
            String type = s.nextLine();
            if("Qq".contains(type)){
                break;
            }
            System.out.println("Enter Movie title: ");
            String title = s.nextLine();

            Movie movie1 = Movie.getMovie(type, title);
            movie1.watchMovie();
        }

    }
}
