package delivery.model;

public class Order {

    private final String orderId;
    private final String destination;
    private final double weightKg;
    private final double distanceKm;

    public Order(String orderId, String destination, double weightKg, double distanceKm) {
        this.orderId = orderId;
        this.destination = destination;
        this.weightKg = Math.max(0.1, weightKg);
        this.distanceKm = Math.max(0.0, distanceKm);
    }

    public String getOrderId() {
        return orderId;
    }

    public String getDestination() {
        return destination;
    }

    public double getWeightKg() {
        return weightKg;
    }

    public double getDistanceKm() {
        return distanceKm;
    }
}