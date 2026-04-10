import java.util.Random;

public class Bouncer {
    private final int CAPACITY;
    private int capacity;

    public Bouncer () {
        this.CAPACITY = 10;
        this.capacity = CAPACITY;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getCAPACITY() {
        return CAPACITY;
    }

    public synchronized void enter(Client client) throws InterruptedException {
        while (capacity < 0) {
            System.out.println("The gig is full, buddy 😎");
            wait();
        }

        System.out.println(client.getName() + " has entered the club.");
        capacity--;
        notifyAll();
    }

    public synchronized void exit(Client client) throws InterruptedException {
        capacity++;
        System.out.println(client.getName() + " has exited 😎");
        notifyAll();
    }
}
