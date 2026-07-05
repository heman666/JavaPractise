package ObserverDesignPattern.SimpleImplementation;

public interface WeatherObservable {
    void addObserver(WeatherObserver o);
    void removeObserver(WeatherObserver o);
    void notifyObservers();
    void setWeatherData(float temp, float hum);
}
