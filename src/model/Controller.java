package model;

import java.time.LocalDate;

public class Controller {
    //Atributes
    int numberOfFlights;

    //Relations
    

    //methods
    public Controller(int numberOfFlights){
        this.numberOfFlights = numberOfFlights;
    }

    public void registerFlight(String flightID, String originCity, String destinationCity, LocalDate departureDate, LocalDate arrivalDate, int maxPassangers) {
        Flight newFlight = new Flight(flightID, originCity, destinationCity, departureDate, arrivalDate, maxPassangers);
    }

    public void registerPassangerInFlight(String documentType, String documentID, String name){
        Passenger newPassenger = new Passenger(documentType, documentID, name);
    }

}
