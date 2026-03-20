package intersection;
import java.util.concurrent.locks.ReentrantLock;

public class Intersection {
    private ReentrantLock lock = new ReentrantLock();
    private int vehicleCount = 0;

    public void enter(Vehicle v) {
        try {
            lock.lock();

            if (vehicleCount > 5) {
                throw new RuntimeException("🚫 Kẹt xe!");
            }

            vehicleCount++;
            System.out.println(" " + v.id + " đang qua ngã tư");

            Thread.sleep(1000);

            vehicleCount--;

        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            lock.unlock();
        }
    }
}
