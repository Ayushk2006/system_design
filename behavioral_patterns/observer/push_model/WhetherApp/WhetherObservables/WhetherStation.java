package behavioral_patterns.observer.push_model.WhetherApp.WhetherObservables;

import java.util.ArrayList;

import behavioral_patterns.observer.push_model.WhetherApp.WhetherObservableData;
import behavioral_patterns.observer.push_model.WhetherApp.WhetherObservers.WhetherObserver;

public class WhetherStation implements WhetherObservable {
    WhetherObservableData whetherData;
    ArrayList<WhetherObserver> observers;

    public WhetherStation() {
        this.observers = new ArrayList<WhetherObserver>();
    }

    @Override
    public void addObserver(WhetherObserver observer) {
        this.observers.add(observer);
    }

    @Override
    public void removeObserver(WhetherObserver observer) {
        this.observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (WhetherObserver observer : observers) {
            observer.update(this.whetherData);
        }
    }

    @Override
    public void setMeasurements(float temprature, float humidity) {
        this.whetherData = new WhetherObservableData(temprature, humidity);
        notifyObservers();
    }
}
