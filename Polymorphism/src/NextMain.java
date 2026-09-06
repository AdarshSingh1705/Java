public class NextMain {
    public static void main(String[] args) {

        Movie movie = Movie.getMovie("A", "Jaws");
        movie.watchMovie();

        Adventure jaws = (Adventure) Movie.getMovie("A", "Jaws");
        jaws.watchMovie();
//        jaws.watchAdventure();

        Object comedy = Movie.getMovie("C", "Airplane");
        Comedy comdeyMovie = (Comedy) comedy;
        comdeyMovie.watchMovie();

        var airplane = Movie.getMovie("C", "Airplane");
        airplane.watchMovie();

        var plane = new Comedy("Airlplane");
        plane.watchComedy();

        Object unkownObject = Movie.getMovie("A", "Airplane");

        if(unkownObject.getClass().getSimpleName() == "Comedy"){ // it not the best way but is an option
            Comedy c = (Comedy) unkownObject;
            c.watchComedy();
        }
        else if(unkownObject instanceof Adventure){
            ((Adventure) unkownObject).watchAdventure();
        }
                                            // pattern matching for instanceof operator
        else if(unkownObject instanceof ScienceFiction syfy){ //  object is assign to an object ot an variables called syfy
            syfy.watchScienceFiction(); // the variable syfy is aleady of typed as ScienceFiction
        }
    }
}
