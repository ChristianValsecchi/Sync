public class ParkingLot {
    private int freeLots;
    private final int CAPACITY;

    public ParkingLot(int capacity) {
        this.CAPACITY = capacity;
        this.freeLots = CAPACITY;
    }

    public synchronized void enter(Vehicle vehicle) throws InterruptedException {
        while (freeLots < vehicle.getType().getVehicleLength()) {
            System.out.println("Vehicle " + vehicle.getName() + " is waiting. All lots are occupied.");
            wait();
        }

        System.out.println("Vehicle " + vehicle.getName() + " has parked. Free lots: " + freeLots);
        freeLots -= vehicle.getType().getVehicleLength();
        notifyAll();

    }

    public synchronized void exit(Vehicle vehicle) throws InterruptedException {
        freeLots += vehicle.getType().getVehicleLength();
        System.out.println("Vehicle " + vehicle.getName() + " has exited. Free lots: " + freeLots);
        notifyAll();
    }

}
