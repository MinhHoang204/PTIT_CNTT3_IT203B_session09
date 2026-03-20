import Traffic_Light.TrafficLight;
import intersection.Intersection;
import simulationEngine.SimulationEngine;

public class Main {
    public static void main(String[] args) {
        Intersection intersection = new Intersection();
        TrafficLight light = new TrafficLight();

        Thread lightThread = new Thread(light);
        lightThread.setDaemon(true);
        lightThread.start();

        SimulationEngine engine = new SimulationEngine(intersection);
        engine.start();
    }
}