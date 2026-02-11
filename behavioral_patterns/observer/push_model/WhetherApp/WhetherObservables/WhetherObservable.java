package behavioral_patterns.observer.push_model.WhetherApp.WhetherObservables;

import behavioral_patterns.observer.push_model.WhetherApp.WhetherObservers.WhetherObserver;

public interface WhetherObservable {
    public void addObserver(WhetherObserver observer);

    public void removeObserver(WhetherObserver observer);

    public void notifyObservers();

    public void setMeasurements(float temprature, float humidity);
}
