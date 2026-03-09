package ObservableDesignPattern;

import java.util.ArrayList;
import java.util.List;

public class WeatherObserverable implements Observable{
    List<Observer> obs;
    String weather;
    WeatherObserverable(){
        this.obs= new ArrayList<>();
        this.weather="0 c";
    }
    public void addObserver(Observer obs){
        this.obs.add(obs);
    }
    public void removeObserver(Observer obs){
        this.obs.remove(obs);
    }

    public void NotifyObservers() {
        for(Observer ob : obs){
            ob.update();
        }
    }
    public void setReadings(String weather) {
        this.weather = weather;
        NotifyObservers();
    }
}
