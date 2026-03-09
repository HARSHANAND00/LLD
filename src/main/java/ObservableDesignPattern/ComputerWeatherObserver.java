package ObservableDesignPattern;

public class ComputerWeatherObserver implements Observer{
    WeatherObserverable weatherObservable;
    ComputerWeatherObserver(WeatherObserverable weatherObservable){
        this.weatherObservable=weatherObservable;
    }
    public void showUpdatedWeather(){
        System.out.println(weatherObservable.weather + "updated in computer");
    }
    public void update() {
        showUpdatedWeather();
    }
}
