package vehicles;

class Vehicle {
    public static String MAKE = "Augur";
    public static int numVehicles = 0;

    private String chassisNo;
    private String model;

    public Vehicle(String model) {
        numVehicles++;
        this.chassisNo = "ch" + numVehicles;
        this.model = model;
        System.out.println("Vehicle manufactured");
    }

    public static class Engine {
        private static final String MAKE = "Predicter";
        private static final int CAPACITY = 1600;

        public static String getMake() {
            return MAKE;
        }

        public static int getCapacity() {
            return CAPACITY;
        }
    }

    public static void setMake(String make) {
        MAKE = make;
    }

    public String getChassisNo() {
        return chassisNo;
    }

    public void setChassisNo(String chassisNo) {
        this.chassisNo = chassisNo;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    @Override
    public String toString() {
        return "The vehicle is manufactured by: " + MAKE + "\n"
                + "The model type is " + model + "\n"
                + "The chassis number is " + chassisNo + "\n"
                + "The engine make is " + Engine.getMake() + "\n"
                + "The engine capacity is " + Engine.getCapacity();
    }
}

public class TestVehicle {
    public static void printTotalVehicles() {
        System.out.println("Number of vehicles manufactured: " + Vehicle.numVehicles);
    }

    public static void main(String[] args) {
        System.out.println("Manufacturer: " + Vehicle.MAKE);
        System.out.println("Number of vehicles manufactured: " + Vehicle.numVehicles);

        Vehicle vehicle1 = new Vehicle("Vision");
        System.out.println(vehicle1.toString());

        Vehicle vehicle2 = new Vehicle("Edict");
        System.out.println(vehicle2.toString());

        vehicle2.setMake("Seer");
        System.out.println(vehicle1.toString());
        System.out.println(vehicle2.toString());

        printTotalVehicles();
    }
}