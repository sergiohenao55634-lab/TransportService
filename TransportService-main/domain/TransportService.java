package domain;

public abstract class TransportService {
    private int ID;
    private String type;
    private String information;

    public abstract double getfare();

    public TransportService(int ID, String type, String information) {
        setID(ID);
        setInformation(information);
        setType(type);
    }

    public int getID() {
        return ID;
    }
    public void setID(int ID) {
        if (ID <= 0) {
            throw new IllegalStateException();
        }
        this.ID = ID;
    }
    public String getType() {
        return type;
    }
    public void setType(String type) {
        this.type = type;
    }
    public String getInformation() {
        return information;
    }
    public void setInformation(String information) {
        this.information = information;
    }

}
