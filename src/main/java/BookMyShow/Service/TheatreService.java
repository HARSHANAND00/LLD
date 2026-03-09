package BookMyShow.Service;

import BookMyShow.Repository.TheatreRepository;
import BookMyShow.model.Theatre;
import lombok.AllArgsConstructor;

import java.util.List;
@AllArgsConstructor
public class TheatreService {

    private final TheatreRepository theatreRepository;

    public Theatre createTheatre(String id, String name) {
        Theatre theatre = new Theatre(id, name);
        theatreRepository.save(theatre);
        return theatre;
    }

    public Theatre getTheatre(String id) {
        return theatreRepository.getById(id);
    }

    public List<Theatre> getAllTheatres() {
        return theatreRepository.getAll();
    }

    public boolean updateTheatre(String id, String name) {
        Theatre theatre = new Theatre(id, name);
        return theatreRepository.update(id, theatre);
    }

    public boolean deleteTheatre(String id) {
        return theatreRepository.delete(id);
    }
}