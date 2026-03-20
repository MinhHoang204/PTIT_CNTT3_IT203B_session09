package entity;

public class PriorityVehicle extends Vehicle{
    public PriorityVehicle(String id, Intersection intersection) {
        super(id, 2, 10, intersection);
    }

    @Override
    public void move() {
        System.out.println(" " + id + " ưu tiên, vượt đèn!");
        intersection.enter(this);
    }
}
