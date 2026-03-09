package ObservableDesignPattern;

public interface Observable {

    void addObserver(Observer obs);

    void removeObserver(Observer obs);

    void NotifyObservers();

    void setReadings(String weather);
}
