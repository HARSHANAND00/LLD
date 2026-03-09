package ObservableDesignPattern;

public class Main {
    public static void main(String []args){
        WeatherObserverable weatherObs= new WeatherObserverable();
        MobileWeatherObserver mobile = new MobileWeatherObserver(weatherObs);
        ComputerWeatherObserver comp = new ComputerWeatherObserver(weatherObs);
        weatherObs.addObserver(mobile);
        weatherObs.addObserver(comp);
        weatherObs.setReadings("37 c");
        weatherObs.removeObserver((mobile));
        weatherObs.setReadings("12 c");
    }
}
