package BookMyShow.Service;
import BookMyShow.Repository.ShowRepository;
import BookMyShow.model.Screen;
import BookMyShow.model.Show;
import BookMyShow.model.Theatre;
import lombok.AllArgsConstructor;

import java.util.Date;
import java.util.List;
@AllArgsConstructor
public class ShowService {

    private final ShowRepository showRepository;

    public Show createShow(
            String id,
            String movie,
            Date startDate,
            Date endDate,
            Theatre theatre,
            Screen screen
    ) {
        Show show = new Show(id, movie, startDate, endDate, theatre, screen);
        showRepository.save(show);
        return show;
    }

    public Show getShow(String id) {
        return showRepository.getById(id);
    }

    public List<Show> getAllShows() {
        return showRepository.getAll();
    }

    public boolean updateShow(
            String id,
            String movie,
            Date startDate,
            Date endDate,
            Theatre theatre,
            Screen screen
    ) {
        Show show = new Show(id, movie, startDate, endDate, theatre, screen);
        return showRepository.update(id, show);
    }

    public boolean deleteShow(String id) {
        return showRepository.delete(id);
    }
    public List<Show> getShowsByMovieTitle(String movieTitle) {
        return showRepository.getAll()
                .stream()
                .filter(show -> show.getMovie().equalsIgnoreCase(movieTitle))
                .toList();
    }
}