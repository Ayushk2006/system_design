package behavioral_patterns.observer.push_model.WhetherApp.WhetherObservers;

import behavioral_patterns.observer.push_model.WhetherApp.WhetherObservableData;

public class CurrentHumidityDisplay implements WhetherObserver {
    @Override
    public void update(WhetherObservableData data) {
        System.out.println("Current Humidity: " + data.getHumidity());
    }

}
