import java.util.Random;

public class Vehicle extends Thread {
    private Random rnd;
    private ParkingLot parking;
    private VehicleType type;

    public Vehicle(String name, ParkingLot parking, VehicleType type) {
        super(name);                //setName(name)
        this.rnd = new Random();
        this.parking = parking;
        this.type = type;
    }

    public VehicleType getType() {return type;}

    @Override
    public void run() {
        //guida
        try {
            int driveTime = 2000 + rnd.nextInt(3000);
            sleep(driveTime);  //3000 pk min 2sec, max 5sec

            //cerca di entrare
            parking.enter(this);

            // se entra parcheggia

            int parkingTime = 3000 + rnd.nextInt(5000);
            sleep(parkingTime); //5000 pk min 3sec, max 8sec

            //esce
            parking.exit(this);

        } catch (InterruptedException e) {
            interrupt();
        }
    }
}
