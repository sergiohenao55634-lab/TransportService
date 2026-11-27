package domain;

public class Taxi extends DistanceBasedService{
    private double baseFare;

    public Taxi(int ID, String type, String information, double pricePerKilometer, double distance, double baseFare) {
        super(ID, type, information, pricePerKilometer, distance);
        this.baseFare = baseFare;
    }

    public double getBaseFare() {
        return baseFare;
    }

    public void setBaseFare(double baseFare) {
        if(baseFare <= 0){
            throw new IllegalArgumentException("Base fare must be a positive integer.");
        }
        this.baseFare = baseFare;
    }
    @Override 
    public double getfare(){
        return baseFare + (getDistance() * getPricePerKilometer());
    }
    
}