
import java.util.List;


public class Main {
    public static void main(String[] args) {
        List<Movie> movies = MovieLoader.loadMovies("movies.json");
        MovieService service = new MovieService();

        System.out.println("Все фильмы:");
        service.printMovies(movies);

        System.out.println("Поиск по названию 'omens':");
        service.searchByName(movies, "omens");

        System.out.println("Сортировка по году (по возрастанию):");
        service.sortByYear(movies, true);

        System.out.println("Сортировка по году (по убыванию):");
        service.sortByYear(movies, false);

        System.out.println("Сортировка по названию (по возрастанию):");
        service.sortByName(movies, true);

        System.out.println("Сортировка по режиссеру (по убыванию):");
        service.sortByDirector(movies, false);


        System.out.println("Основной список после всех операций (порядок сохранен):");
        service.printMovies(movies);





    }
}