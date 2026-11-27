package domain;

public class Train extends DistanceBasedService {
    private double railwayService;

    public Train(int ID, String type, String information, double pricePerKilometer, double distance,
            double railwayService) {
        super(ID, type, information, pricePerKilometer, distance);
        setRailwayService(railwayService);
    }
    public double getRailwayService() {
        return railwayService;
    }

    public void setRailwayService(double railwayService) {
        if(railwayService <= 0){
            throw new IllegalArgumentException("Railway service must be a positive integer.");
        }
        this.railwayService = railwayService;
    }
    @Override
    public double getfare(){
        return railwayService + (getDistance() * getPricePerKilometer());
    }
}
