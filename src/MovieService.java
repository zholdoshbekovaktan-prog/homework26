import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;



public class MovieService {

    public void printMovies(List<Movie> movies) {
        for (Movie movie : movies) {
            System.out.println(movie);
        }

        System.out.println("----------------------------------------");
    }

    public void searchByName(List<Movie> movies, String query) {
        String search = query.toLowerCase();
        boolean found = false;

        for (Movie movie : movies) {
            if (movie.getName() != null && movie.getName().toLowerCase().contains(search)) {
                System.out.println(movie);
                found = true;
            }
        }


        if (!found) {
            System.out.println("Фильмы по запросу \"" + query + "\" не найдены.");
        }

        System.out.println("----------------------------------------");
    }






}
