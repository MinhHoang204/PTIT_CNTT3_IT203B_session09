package simulationEngine;
import factory.VehicleFactory;
import intersection.Intersection;

import java.util.concurrent.*;

public class SimulationEngine {
    private ExecutorService pool = Executors.newFixedThreadPool(10);
    private Intersection intersection;

    public SimulationEngine(Intersection intersection) {
        this.intersection = intersection;
    }

    public void start() {
        for (int i = 0; i < 20; i++) {
            Vehicle v = VehicleFactory.createVehicle(intersection);
            pool.submit(v);
        }
    }
}
