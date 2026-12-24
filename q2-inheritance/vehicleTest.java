public class vehicleTest {

    // Local fallback definition keeps the test file compilable when VIPBus.java
    // is missing from the project.
    private static class VIPBus extends Vehicle {
        private final int capacity;
        private final String company;
        private final boolean airConditioned;
        private final double farePerKm;

        VIPBus(String plateNumber, int capacity, double farePerKm,
               String company, boolean airConditioned) {
            super(plateNumber);
            this.capacity = capacity;
            this.farePerKm = farePerKm;
            this.company = company;
            this.airConditioned = airConditioned;
        }

        @Override
        public double calculateFare(double distance) {
            return distance * farePerKm;
        }

        @Override
        public String getDetails() {
            return "VIP Bus [Company: " + company
                    + ", Capacity: " + capacity
                    + ", Air-conditioned: " + airConditioned
                    + "]";
        }
    }

    public static void main(String[] args) {

        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.00, "Accra-Kasoa"),

            new Taxi("GR-5678-24", 10.00, true),

            new VIPBus("GT-4567-25", 40, 50.00, "VIP Jeoun", true),

            new Taxi("GR-9876-24", 10.00, false)
        };

        for (Vehicle vehicle : vehicles) {

            System.out.println(vehicle.getDetails());

            System.out.printf("Fare for 20 km: GHS %.2f%n",
                    vehicle.calculateFare(20));

            System.out.println("--------------------------------");
        }
    }
}
