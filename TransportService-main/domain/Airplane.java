package domain;

public class Airplane extends TransportService {
    private double baseFare;
    private double valuePerKilogram;
    private double baggageWeight;

    public Airplane(int ID, String type, String information, double baseFare, double valuePerKilogram,
            double baggageWeight) {
        super(ID, type, information);
        setBaseFare(baseFare);
        setvaluePerKilogram(valuePerKilogram);
        setbaggageWeight(baggageWeight);
    }

    public double getBaseFare() {
        return baseFare;
    }

    public void setBaseFare(double baseFare) {
        if (baseFare <= 0) {
            throw new IllegalArgumentException("Base fare must be a positive integer.");
        }
        this.baseFare = baseFare;
    }

    public double getvaluePerKilogram() {
        return valuePerKilogram;
    }

    public void setvaluePerKilogram(double valuePerKilogram) {
        if (valuePerKilogram <= 0) {
            throw new IllegalArgumentException("Value of kilogram must be a positive integer.");
        }
        this.valuePerKilogram = valuePerKilogram;
    }

    public double getbaggageWeight() {
        return baggageWeight;
    }

    public void setbaggageWeight(double baggageWeight) {
        if (baggageWeight <= 0) {
            throw new IllegalArgumentException("Kilogram of baggage must be a positive integer.");
        }
        this.baggageWeight = baggageWeight;
    }

    @Override
    public double getfare() {
        return baseFare + (valuePerKilogram * baggageWeight);
    }
}
