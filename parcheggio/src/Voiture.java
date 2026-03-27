import java.util.Random;

public class Voiture extends Thread {
    private Random rnd;
    private ParkingLot parking;

    public Voiture (String name, ParkingLot parking) {
        super(name);
        this.rnd = new Random();
        this.parking = parking;
    }


    @Override
    public void run() {
        //guida
        try {
            sleep(2000+rnd.nextInt(3000));  //3000 pk min 2sec, max 5sec
            //cerca di entrare
            parking.enter(this);
            // se entra parcheggia
            sleep(3000+rnd.nextInt(5000)); //5000 pk min 3sec, max 8sec
            //esce
            parking.exit(this);

        } catch (InterruptedException e) {
            interrupt();
        }
    }
}
