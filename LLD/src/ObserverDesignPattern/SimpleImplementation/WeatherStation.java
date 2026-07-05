package ObserverDesignPattern.SimpleImplementation;

import java.util.ArrayList;
import java.util.List;

public class WeatherStation  implements WeatherObservable{
    private List<WeatherObserver> observerList;
    private WeatherData data;

    public WeatherStation() {
        this.observerList = new ArrayList<>();
    }

    @Override
    public void addObserver(WeatherObserver o) {
        observerList.add(o);
    }

    @Override
    public void removeObserver(WeatherObserver o) {
        observerList.remove(o);
    }

    @Override
    public void notifyObservers() {
        for(WeatherObserver observer: observerList){
            observer.update(data);
        }
    }

    @Override
    public void setWeatherData(float temp, float hum){
        this.data = new WeatherData(temp, hum);
        this.notifyObservers();
    }

}
