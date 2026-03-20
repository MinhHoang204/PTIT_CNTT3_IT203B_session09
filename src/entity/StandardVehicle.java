package entity;

public class StandardVehicle extends Vehicle{
    public StandardVehicle(String id, Intersection intersection) {
        super(id, 1, 1, intersection);
    }

    @Override
    public void move() {
        intersection.enter(this);
    }
}
