package view;

import domain.*;

public class Main {
    public static void main(String[] args) {

        TransportService[] services = {
                new Taxi(1, "Taxi", "Taxi from TAXIA", 1480, 10, 3700),
                new Bus(2, "Bus", "This is a SOCOBUSE's bus", 3250),
                new Train(3, "Train", "Medellin train", 1250, 17, 4400),
                new Airplane(4, "Airplane", "Domestic flight", 250000, 150000, 1),
                new Boat(5, "cruise", "TrasAtlantic cruise", 5000, 500, 500000, 500000),
        };

        for (TransportService service : services) {
            System.out.println("ID: " + service.getID());
            System.out.println("Type: " + service.getType());
            System.out.println("Information: " + service.getInformation());
            System.out.println("Fare in colombian pesos: $" + service.getfare());
            System.out.println("");

        }
    }
}