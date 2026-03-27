import java.util.ArrayList;

public class Main {
    public static void main(String[] args) throws InterruptedException {

        /*
         * 1) il parcheggio chiude dopo X secondi
         * 2) ogni auto vuole un posto specifico
         * 3) Non tutti i veicoli sono uguali. (auto, 1; camion, 2 ...)
         */

        final int maxCapacity = 5;
        final int maxVehicles = 10;
        ArrayList<Voiture> voitures = new ArrayList<>();

        ParkingLot parkingLot = new ParkingLot(maxCapacity);

        for (int i = 0; i < maxVehicles; i++)
            voitures.add(new Voiture("AUTO-" + (i+1), parkingLot));

        for (Voiture v : voitures) v.start();
        for (Voiture v : voitures) v.join();

        System.out.println("Parcheggio chiude");

    }
}
