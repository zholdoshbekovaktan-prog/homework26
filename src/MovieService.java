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



    public void sortByYear(List<Movie> movies, boolean ascending) {
        List<Movie> copy = new ArrayList<>(movies);

        Comparator<Movie> comparator = Comparator.comparingInt(Movie::getYear);
        if (!ascending) {
            comparator = comparator.reversed();
        }
        copy.sort(comparator);
        printMovies(copy);
    }

    public void sortByName(List<Movie> movies, boolean ascending) {
        List<Movie> copy = new ArrayList<>(movies);
        Comparator<Movie> comparator = Comparator.comparing(m -> m.getName().toLowerCase());
        if (!ascending) {
            comparator = comparator.reversed();
        }
        copy.sort(comparator);
        printMovies(copy);
    }


    public void sortByDirector(List<Movie> movies, boolean ascending) {
        List<Movie> copy = new ArrayList<>(movies);
        Comparator<Movie> comparator = Comparator.comparing(m -> {
            if (m.getDirector() == null || m.getDirector().getFullName() == null) {
                return "";
            }
            return m.getDirector().getFullName().toLowerCase();
        });

        if (!ascending) {
            comparator = comparator.reversed();
        }
        copy.sort(comparator);
        printMovies(copy);
    }


}
