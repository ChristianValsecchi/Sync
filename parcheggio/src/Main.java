import java.util.ArrayList;
import java.util.Random;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        /*
         * 1) il parcheggio chiude dopo X secondi
         * 2) ogni auto vuole un posto specifico
         * 3) Non tutti i veicoli sono uguali. (auto, 1; camion, 2 ...)
         */

        final Random rnd = new Random();
        final int maxCapacity = 5;
        final int maxVehicles = 10;

        VehicleType[] types = VehicleType.values();
        ArrayList<Vehicle> vehicles = new ArrayList<>();

        ParkingLot parkingLot = new ParkingLot(maxCapacity);

        for (int i = 0; i < maxVehicles; i++) {
            VehicleType type = types[rnd.nextInt(types.length)];
            vehicles.add(
                    new Vehicle(type + "-" + (i+1), parkingLot, type));
        }

        for (Vehicle v : vehicles) v.start();
        for (Vehicle v : vehicles) v.join();

        System.out.println("The parking lot has closed.");

    }
}
