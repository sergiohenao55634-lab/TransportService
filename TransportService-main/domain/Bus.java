package domain;

public class Bus extends TransportService{
    private double pricePerPassengers;

    public Bus(int ID, String type, String information, double pricePerPassengers) {
        super(ID, type, information);
        this.pricePerPassengers = pricePerPassengers;
    }

    public double getPricePerPassengers() {
        return pricePerPassengers;
    }

    public void setPricePerPassengers(double pricePerPassengers) {
        if(pricePerPassengers <= 0){
            throw new IllegalArgumentException("Price per passenger must be a positive integer.");
        }
        this.pricePerPassengers = pricePerPassengers;
    }
    @Override 
    public double getfare(){
        return pricePerPassengers;
    }
}