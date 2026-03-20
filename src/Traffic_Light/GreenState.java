package Traffic_Light;

public class GreenState implements LightState{
    public void handle(TrafficLight light) {
        sleep(3000);
        light.setState(new YellowState());
    }

    public String getColor() {
        return "GREEN";
    }

    private void sleep(int ms) {
        try { Thread.sleep(ms); } catch (Exception e) {}
    }
}
