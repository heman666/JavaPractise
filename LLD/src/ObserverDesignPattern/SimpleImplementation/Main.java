package ObserverDesignPattern.SimpleImplementation;

public class Main {
    public static void main(String[] args) {
        WeatherObservable station = new WeatherStation();
        WeatherObserver display = new WeatherDisplay();

        station.setWeatherData(100f, 200f);

        station.addObserver(display);

        station.setWeatherData(50f, 100f);

    }
}
