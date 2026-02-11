package behavioral_patterns.observer.push_model.WhetherApp;

public class WhetherObservableData {
    private float temprature;
    private float humidity;

    public WhetherObservableData(float temprature, float humidity) {
        this.temprature = temprature;
        this.humidity = humidity;
    }

    public float getTemprature() {
        return temprature;
    }

    public float getHumidity() {
        return humidity;
    }
}
