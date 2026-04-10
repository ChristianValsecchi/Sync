import java.util.Random;

public class Client extends Thread {
    private Random rnd;
    private Bouncer bouncer;
    private int age;

    public Client (Bouncer b, String name) {
        super(name);
        this.bouncer = new Bouncer();
        rnd = new Random();
        this.age = rnd.nextInt(14, 40);
    }

    public int getAge() {
        return age;
    }

    @Override
    public void run() {
        try {
            sleep(rnd.nextInt(2000, 5000));
            bouncer.enter(this);

            sleep(rnd.nextInt(1000,5000));
            bouncer.exit(this);
        } catch (InterruptedException e) {
            interrupt();
        }


    }
}
