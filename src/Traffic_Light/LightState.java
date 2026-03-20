package Traffic_Light;

public interface LightState {
    void handle(TrafficLight light);
    String getColor();
}
