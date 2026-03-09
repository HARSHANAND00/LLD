package BookMyShow.model;

import lombok.Getter;

import java.util.HashMap;

@Getter
public class Theatre {
    private final String id;
    private final String name;
    private final HashMap<String, Screen> screens= new HashMap<>();

    public Theatre(String id, String name){
        this.id=id;
        this.name=name;
    }
    public void addScreen(Screen screen){
        screens.put(screen.getId(),screen);
    }
    public Screen getScreen(String screenId){
        return screens.get(screenId);
    }
}
