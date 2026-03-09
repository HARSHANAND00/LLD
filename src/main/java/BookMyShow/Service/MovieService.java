package BookMyShow.Service;

import BookMyShow.Repository.MovieRepository;
import BookMyShow.model.Movie;
import lombok.AllArgsConstructor;

import java.util.List;
@AllArgsConstructor
public class MovieService {

    private final MovieRepository movieRepository;

    public Movie createMovie(String id, String name, int durationInMins) {
        Movie movie = new Movie(id, name, durationInMins);
        movieRepository.save(movie);
        return movie;
    }

    public Movie getMovie(String id) {
        return movieRepository.getById(id);
    }

    public List<Movie> getAllMovies() {
        return movieRepository.getAll();
    }

    public boolean updateMovie(String id, String name, int durationInMins) {
        Movie movie = new Movie(id, name, durationInMins);
        return movieRepository.update(id, movie);
    }

    public boolean deleteMovie(String id) {
        return movieRepository.delete(id);
    }

}