import com.google.gson.Gson;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;


public class MovieLoader {

    public static List<Movie> loadMovies(String fileName) {
        Gson gson = new Gson();
        try (FileReader reader = new FileReader(fileName)) {
            MoviesData data = gson.fromJson(reader, MoviesData.class);

            if (data != null && data.getMovies() != null) {
                return data.getMovies();
            }
        }
        catch (IOException e) {
            System.out.println("Ошибка при чтении файла: " + e.getMessage());
        }
        return new ArrayList<>();
    }


}
