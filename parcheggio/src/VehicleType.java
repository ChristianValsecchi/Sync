
// ENUM è una classe che contiene solo COSTANTI

public enum VehicleType {
    CAR(1), CAMION(2), AUTOBUS(3);         //sono oggetti

    private final int vehicleLength;

    VehicleType(int vehicleLength) {
        this.vehicleLength = vehicleLength;
    }

    public int getVehicleLength() {return this.vehicleLength;}

}
