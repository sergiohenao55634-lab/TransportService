package domain;

public class Boat extends DistanceBasedService {
    private double baseFare;
    private double boardingFee;

    public Boat(int ID, String type, String information, double pricePerKilometer, double distance, double baseFare,
            double boardingFee) {
        super(ID, type, information, pricePerKilometer, distance);
        setBaseFare(baseFare);
        setBoardingFee(boardingFee);
    }

    public double getBaseFare() {
        return baseFare;
    }

    public void setBaseFare(double baseFare) {
        if (baseFare <= 0) {
            throw new IllegalArgumentException("Base fare  must be a positive integer");
        }
        this.baseFare = baseFare;
    }

    public double getBoardingFee() {
        return boardingFee;
    }

    public void setBoardingFee(double boardingFee) {
        if (boardingFee <= 0) {
            throw new IllegalArgumentException("Boarding fee must be a positive integer");
        }
        this.boardingFee = boardingFee;
    }
    @Override
    public double getfare(){
        return baseFare + boardingFee + (getDistance() * getPricePerKilometer());
    }
}
