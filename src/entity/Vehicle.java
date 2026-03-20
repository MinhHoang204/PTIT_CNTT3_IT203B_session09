package entity;

abstract class Vehicle implements Runnable{
    protected String id;
    protected int speed;
    protected int priority;
    protected Intersection intersection;

    public Vehicle(String id, int speed, int priority, Intersection intersection) {
        this.id = id;
        this.speed = speed;
        this.priority = priority;
        this.intersection = intersection;
    }

    public abstract void move();

    @Override
    public void run() {
        try {
            move();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public int getPriority() {
        return priority;
    }
}
