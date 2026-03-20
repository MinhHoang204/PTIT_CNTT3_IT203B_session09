package Traffic_Light;

public class RedState implements LightState{
    public void handle(TrafficLight light) {
        sleep(3000);
        light.setState(new GreenState());
    }

    public String getColor() {
        return "RED";
    }

    private void sleep(int ms) {
        try { Thread.sleep(ms); } catch (Exception e) {}
    }
}
