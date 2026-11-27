package domain;

public abstract class DistanceBasedService extends TransportService {
    private double pricePerKilometer;
    private double distance;

    public DistanceBasedService(int ID, String type, String information, double pricePerKilometer, double distance) {
        super(ID, type, information);
        setPricePerKilometer(pricePerKilometer);
        setDistance(distance);
    }

    public double getPricePerKilometer() {
        return pricePerKilometer;
    }

    public void setPricePerKilometer(double pricePerKilometer) {
        if (pricePerKilometer <= 0.0) {
            throw new IllegalArgumentException("Price per kilometer must be a positive integer");
        }
        this.pricePerKilometer = pricePerKilometer;
    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        if (distance <= 0.0) {
            throw new IllegalArgumentException("Distance must be a positive integer");
        }
        this.distance = distance;
    }

}
