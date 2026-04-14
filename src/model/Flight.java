package model;

import java.time.LocalDate;

public class Flight {
    //Atributes
    String flightID;
    String originCity;
    String destinationCity;
    LocalDate departurDate;
    LocalDate arrivalDate;
    int maxPassangers;

    //Relations


    //methods
    public Flight(String flightID, String originCity, String destinationCity, LocalDate departureDate, LocalDate arrivalDate, int maxPassangers){
        this.flightID = flightID;
        this.originCity = originCity;
        this.destinationCity = destinationCity;
        this.departurDate = departureDate;
        this.arrivalDate = arrivalDate;
        this.maxPassangers = maxPassangers;
    }
}
