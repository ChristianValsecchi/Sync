public class ParkingLot {
    private int freeLots;
    private final int CAPACITY;

    public ParkingLot(int capacity) {
        this.CAPACITY = capacity;
        this.freeLots = CAPACITY;
    }

    public synchronized void enter(Voiture voiture) throws InterruptedException {
        while (freeLots == 0) {
            System.out.println("La voiture " + voiture.getName() + "est en train d'attendre. Places libres: " + freeLots);
            wait();
        }

        System.out.println("La voiture " + voiture.getName() + "a entrée dans le place. Places libres: " + freeLots);
        freeLots--;
        notifyAll();

    }

}
