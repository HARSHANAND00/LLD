package BookMyShow.Repository;

import BookMyShow.model.Theatre;
import java.util.*;

public class TheatreRepository {

    private final Map<String, Theatre> theatreStore = new HashMap<>();

    // CREATE
    public void save(Theatre theatre) {
        theatreStore.put(theatre.getId(), theatre);
    }

    // READ - by id
    public Theatre getById(String theatreId) {
        return theatreStore.get(theatreId);
    }

    // READ - all
    public List<Theatre> getAll() {
        return new ArrayList<>(theatreStore.values());
    }

    // UPDATE
    public boolean update(String theatreId, Theatre updatedTheatre) {
        if (!theatreStore.containsKey(theatreId)) {
            return false;
        }
        theatreStore.put(theatreId, updatedTheatre);
        return true;
    }

    // DELETE
    public boolean delete(String theatreId) {
        return theatreStore.remove(theatreId) != null;
    }
}
