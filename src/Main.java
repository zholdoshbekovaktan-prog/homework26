import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        List<Movie> movies = MovieLoader.loadMovies("movies.json");
        MovieService service = new MovieService();

        System.out.println("Все фильмы:");
        service.printMovies(movies);

        System.out.println("Поиск по названию 'omens':");
        service.searchByName(movies, "omens");

        System.out.println("Сортировка по году (по убыванию):");
        service.sortByYear(movies, false);

        System.out.println("Сортировка по названию (по возрастанию):");
        service.sortByName(movies, true);

        System.out.println("Сортировка по режиссеру (по убыванию):");
        service.sortByDirector(movies, false);

        System.out.println("Основной список после всех операций:");
        service.printMovies(movies);

        MovieSearchService searchService = new MovieSearchService();

        System.out.println("--- Фильмы по актёру ---");
        List<Movie> actorMovies = searchService.findMoviesByActor(movies, "david tennant");
        searchService.printMovies(actorMovies);

        System.out.println("--- Сортировка выборки по году (основной список не меняется) ---");
        List<Movie> sortedSelection = searchService.sortSelectionByYearAsc(actorMovies);
        searchService.printMovies(sortedSelection);

        System.out.println("--- Фильмы по режиссёру ---");
        searchService.printMovies(searchService.findMoviesByDirector(movies, "douglas mackinnon"));

        System.out.println("--- Фильмы по году ---");
        searchService.printMovies(searchService.findMoviesByYear(movies, 2019));

        System.out.println("--- Фильмы и роли актёра ---");
        searchService.printLines(searchService.findMoviesAndRolesByActor(movies, "david tennant"));

        System.out.println("--- Все актёры и их роли ---");
        Map<String, List<String>> allActors = searchService.getAllActorsWithRoles(movies);
        searchService.printActorsMap(allActors);
    }
}