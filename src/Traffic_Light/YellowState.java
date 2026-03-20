package Traffic_Light;

public class YellowState implements LightState{
    public void handle(TrafficLight light) {
        sleep(1000);
        light.setState(new RedState());
    }

    public String getColor() {
        return "YELLOW";
    }

    private void sleep(int ms) {
        try { Thread.sleep(ms); } catch (Exception e) {}
    }
}
