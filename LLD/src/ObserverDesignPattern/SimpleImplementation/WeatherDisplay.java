package ObserverDesignPattern.SimpleImplementation;

public class WeatherDisplay implements WeatherObserver{
    @Override
    public void update(WeatherData data) {
        System.out.println("Weather Display is updated with the latest data from Observable: " + data.getHumidity());
    }
}
