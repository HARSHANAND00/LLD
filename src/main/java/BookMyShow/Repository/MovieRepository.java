package BookMyShow.Repository;

import BookMyShow.model.Movie;

import java.util.*;

public class MovieRepository {

    private final Map<String, Movie> movieStore = new HashMap<>();

    // CREATE
    public void save(Movie movie) {
        movieStore.put(movie.getId(), movie);
    }

    // READ - by id
    public Movie getById(String movieId) {
        return movieStore.get(movieId);
    }

    // READ - all movies
    public List<Movie> getAll() {
        return new ArrayList<>(movieStore.values());
    }

    // UPDATE
    public boolean update(String movieId, Movie updatedMovie) {
        if (!movieStore.containsKey(movieId)) {
            return false;
        }
        movieStore.put(movieId, updatedMovie);
        return true;
    }

    // DELETE
    public boolean delete(String movieId) {
        return movieStore.remove(movieId) != null;
    }
}
