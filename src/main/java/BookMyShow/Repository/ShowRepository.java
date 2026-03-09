package BookMyShow.Repository;

import BookMyShow.model.Show;

import java.util.*;

public class ShowRepository {

    private final Map<String, Show> showStore = new HashMap<>();

    // CREATE
    public void save(Show show) {
        showStore.put(show.getId(), show);
    }

    // READ - by id
    public Show getById(String showId) {
        return showStore.get(showId);
    }

    // READ - all
    public List<Show> getAll() {
        return new ArrayList<>(showStore.values());
    }

    // UPDATE
    public boolean update(String showId, Show updatedShow) {
        if (!showStore.containsKey(showId)) {
            return false;
        }
        showStore.put(showId, updatedShow);
        return true;
    }

    // DELETE
    public boolean delete(String showId) {
        return showStore.remove(showId) != null;
    }
}
