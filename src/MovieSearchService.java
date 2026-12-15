import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class MovieSearchService {

    public List<Movie> findMoviesByActor(List<Movie> movies, String actorName) {
        Map<String, List<Movie>> map = new HashMap<>();

        for (Movie movie : movies) {
            if (movie.getCast() != null) {
                for (Cast cast : movie.getCast()) {
                    String key = cast.getFullName().toLowerCase();
                    if (!map.containsKey(key)) {
                        map.put(key, new ArrayList<>());
                    }
                    if (!map.get(key).contains(movie)) {
                        map.get(key).add(movie);
                    }
                }
            }
        }

        List<Movie> result = map.get(actorName.toLowerCase());
        if (result == null) {
            return new ArrayList<>();
        }
        return new ArrayList<>(result);
    }

    public List<Movie> findMoviesByDirector(List<Movie> movies, String directorName) {
        Map<String, List<Movie>> map = new HashMap<>();

        for (Movie movie : movies) {
            if (movie.getDirector() != null) {
                String key = movie.getDirector().getFullName().toLowerCase();
                if (!map.containsKey(key)) {
                    map.put(key, new ArrayList<>());
                }
                if (!map.get(key).contains(movie)) {
                    map.get(key).add(movie);
                }
            }
        }

        List<Movie> result = map.get(directorName.toLowerCase());
        if (result == null) {
            return new ArrayList<>();
        }
        return new ArrayList<>(result);
    }

    public List<Movie> findMoviesByYear(List<Movie> movies, int year) {
        Map<Integer, List<Movie>> map = new HashMap<>();

        for (Movie movie : movies) {
            int movieYear = movie.getYear();
            if (!map.containsKey(movieYear)) {
                map.put(movieYear, new ArrayList<>());
            }
            if (!map.get(movieYear).contains(movie)) {
                map.get(movieYear).add(movie);
            }
        }

        List<Movie> result = map.get(year);
        if (result == null) {
            return new ArrayList<>();
        }
        return new ArrayList<>(result);
    }

    public List<String> findMoviesAndRolesByActor(List<Movie> movies, String actorName) {
        Map<String, List<String>> map = new HashMap<>();

        for (Movie movie : movies) {
            if (movie.getCast() != null) {
                for (Cast cast : movie.getCast()) {
                    String key = cast.getFullName().toLowerCase();
                    if (!map.containsKey(key)) {
                        map.put(key, new ArrayList<>());
                    }
                    String line = movie.getName() + " — роль: " + cast.getRole();
                    if (!map.get(key).contains(line)) {
                        map.get(key).add(line);
                    }
                }
            }
        }

        List<String> result = map.get(actorName.toLowerCase());
        if (result == null) {
            return new ArrayList<>();
        }
        return new ArrayList<>(result);
    }

    public Map<String, List<String>> getAllActorsWithRoles(List<Movie> movies) {
        Map<String, List<String>> sortedActorsMap = new TreeMap<>();

        for (Movie movie : movies) {
            if (movie.getCast() != null) {
                for (Cast cast : movie.getCast()) {
                    String actor = cast.getFullName();
                    if (!sortedActorsMap.containsKey(actor)) {
                        sortedActorsMap.put(actor, new ArrayList<>());
                    }
                    String roleInfo = cast.getRole() + " (" + movie.getName() + ")";
                    if (!sortedActorsMap.get(actor).contains(roleInfo)) {
                        sortedActorsMap.get(actor).add(roleInfo);
                    }
                }
            }
        }

        return sortedActorsMap;
    }

    public List<Movie> sortSelectionByYearAsc(List<Movie> selection) {
        List<Movie> copy = new ArrayList<>(selection);
        Collections.sort(copy, new Comparator<Movie>() {
            @Override
            public int compare(Movie m1, Movie m2) {
                return Integer.compare(m1.getYear(), m2.getYear());
            }
        });
        return copy;
    }

    public List<Movie> sortSelectionByNameAsc(List<Movie> selection) {
        List<Movie> copy = new ArrayList<>(selection);
        Collections.sort(copy, new Comparator<Movie>() {
            @Override
            public int compare(Movie m1, Movie m2) {
                return m1.getName().compareToIgnoreCase(m2.getName());
            }
        });
        return copy;
    }

    public void printMovies(List<Movie> movies) {
        if (movies == null || movies.isEmpty()) {
            System.out.println("Ничего не найдено.");
            return;
        }
        for (Movie movie : movies) {
            System.out.println(movie);
        }
    }

    public void printLines(List<String> lines) {
        if (lines == null || lines.isEmpty()) {
            System.out.println("Ничего не найдено.");
            return;
        }
        for (String line : lines) {
            System.out.println(line);
        }
    }

    public void printActorsMap(Map<String, List<String>> actorsMap) {
        if (actorsMap == null || actorsMap.isEmpty()) {
            System.out.println("Список актёров пуст.");
            return;
        }
        for (Map.Entry<String, List<String>> entry : actorsMap.entrySet()) {
            System.out.println(entry.getKey() + ": " + String.join(", ", entry.getValue()));
        }
    }
}