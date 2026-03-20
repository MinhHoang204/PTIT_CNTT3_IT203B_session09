package Traffic_Light;
import java.util.*;

public class TrafficLight {
    private LightState state = new RedState();
    private List<Observer> observers = new ArrayList<>();

    public void setState(LightState state) {
        this.state = state;
        notifyObservers();
    }

    public String getColor() {
        return state.getColor();
    }

    public void attach(Observer o) {
        observers.add(o);
    }

    public void notifyObservers() {
        for (Observer o : observers) {
            o.update(state.getColor());
        }
    }

    @Override
    public void run() {
        while (true) {
            System.out.println(" Light: " + state.getColor());
            state.handle(this);
        }
    }
}
