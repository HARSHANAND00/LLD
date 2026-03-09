package ObservableDesignPattern;

public class MobileWeatherObserver implements Observer{
    WeatherObserverable weatherObservable;
    MobileWeatherObserver(WeatherObserverable weatherObservable){
        this.weatherObservable=weatherObservable;
    }
    public void showUpdatedWeather(){
        System.out.println(weatherObservable.weather + "Update in mobiles");
    }
    public void update() {
        showUpdatedWeather();
    }
}
