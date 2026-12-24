public class VIPBus extends IntercityBus {

    private boolean hasWifi;

    public VIPBus(String reg, int capacity, double baseFare,
                  String company, boolean hasWifi) {
        super(reg, capacity, baseFare, company);
        this.hasWifi = hasWifi;
    }

    @Override
    public double calculateFare(double km) {
        return super.calculateFare(km) * 1.5;
    }

    public String getDetails() {
        return super.getDetails() + " | Wi-Fi: "
                + (hasWifi ? "Yes" : "No");
    }
}
