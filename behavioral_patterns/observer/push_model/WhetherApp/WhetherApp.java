package behavioral_patterns.observer.push_model.WhetherApp;

import behavioral_patterns.observer.push_model.WhetherApp.WhetherObservables.WhetherStation;
import behavioral_patterns.observer.push_model.WhetherApp.WhetherObservers.CurrentHumidityDisplay;
import behavioral_patterns.observer.push_model.WhetherApp.WhetherObservers.CurrentTempraturDisplay;

public class WhetherApp {
    public static void main(String[] args) {
        WhetherStation weatherStation = new WhetherStation();
        weatherStation.addObserver(new CurrentHumidityDisplay());
        weatherStation.addObserver(new CurrentTempraturDisplay());
        weatherStation.setMeasurements(23, 56);
        weatherStation.setMeasurements(0, 0);
    }
}
