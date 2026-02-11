package behavioral_patterns.observer.push_model.WhetherApp.WhetherObservers;

import behavioral_patterns.observer.push_model.WhetherApp.WhetherObservableData;

public interface WhetherObserver {
    public void update(WhetherObservableData data);
}
