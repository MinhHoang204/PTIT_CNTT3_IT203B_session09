package factory;
import java.util.Random;

public class VehicleFactory {
    private static int counter = 0;
    private static Random random = new Random();

    public static Vehicle createVehicle(Intersection intersection) {
        counter++;
        if (random.nextInt(4) == 0) {
            return new PriorityVehicle("Ambulance-" + counter, intersection);
        }
        return new StandardVehicle("Car-" + counter, intersection);
    }
}
