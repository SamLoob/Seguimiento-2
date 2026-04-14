package ui;

import java.time.LocalDate;
import java.util.Scanner;
import model.Controller;

public class Executable {

    // Attributes
    private Scanner reader;
    private Controller control;

    public Executable() {
        reader = new Scanner(System.in);
    }

    public static void main(String[] args) {
        Executable exe = new Executable();
        exe.showMenu();
    }

    public void showMenu() {

        System.out.print("\033[H\033[2J");

        setNumberofFlights();

        int option = 0;

        do {
            System.out.println("\nMENU PRINCIPAL");
            System.out.println("\n1. Registrar un nuevo vuelo");
            System.out.println("2. Agregar pasajero a un vuelo");
            System.out.println("3. Consultar la información de un vuelo");
            System.out.println("0. Salir del sistema");
            option = reader.nextInt();

            switch (option) {
                case 1:
                    registerFlight();
                    break;
                case 2:
                    registerPassangerInFlight();
                    break;
                case 3:
                    showFlightInformation();
                    break;
                case 0:
                    System.out.println("Gracias por usar nuestros servicios!");
                    break;

                default:
                    System.out.println("Digite una opcion valida");
                    break;
            }

        } while (option != 0);

    }

    // Pending
    public void setNumberofFlights() {

        System.out.print("\033[H\033[2J");
        System.out.println("Bienvenido a Aerolineas Horizonte");
        System.out.print("\nDigite el numero de vuelos a registrar: ");

        int numberOfFlights=reader.nextInt();

        control = new Controller(numberOfFlights);

    }

    // Description: Ask the user for the data to register a flight and call the Controller class to create the Flight object 
    public void registerFlight() {

        reader.nextLine();
        System.out.println("\nRegistro de Vuelo:");
        System.out.println("\nDigite el identificador del vuelo");
        String flightID = reader.nextLine();
        System.out.println("\nDigite su ciudad de origen");
        String originCity = reader.nextLine();
        System.out.println("\nDigite su ciudad de destino");
        String destinationCity = reader.nextLine();
        System.out.println("\nDigite la fecha de salida");
        System.out.println("Year: ");
        int year = reader.nextInt();
        System.out.println("Month: ");
        int month = reader.nextInt();
        System.out.println("Day of month: ");
        int dayOfMonth = reader.nextInt();
        LocalDate departureDate = LocalDate.of(year, month, dayOfMonth);
        System.out.println("\nDigite la fecha de llegada");
        System.out.println("Year: ");
        int year2 = reader.nextInt();
        System.out.println("Month: ");
        int month2 = reader.nextInt();
        System.out.println("Day of month: ");
        int dayOfMonth2 = reader.nextInt();
        LocalDate arrivalDate = LocalDate.of(year, month, dayOfMonth);
        System.out.println("\nDigite el máximo de pasageros");
        int maxPassangers = reader.nextInt();
        control.registerFlight(flightID, originCity, destinationCity, departureDate, arrivalDate, maxPassangers);
        

    }

    // Description: Ask the user for the data to register a passanger in flight and call the Controller class to create the Passenger object 
    public void registerPassangerInFlight() {

        reader.nextLine();
        System.out.println("\nRegistro de Pasajero:");
        System.out.println("\nIndique el tipo de documento del pasajero");
        String documentType = reader.nextLine();
        System.out.println("\nEscriba el documento de identidad del paajero");
        String documentID = reader.nextLine();
        System.out.println("\nEscriba el nombre del pasajero");
        String name = reader.nextLine();
        control.registerPassangerInFlight(documentType, documentID, name);

    }

    // Pending
    public void showFlightInformation() {

        reader.nextLine();
        System.out.println("\nInformacion de un Vuelo:");
        System.out.println("\nDigite el identificador del vuelo");
        String flightID = reader.nextLine();
        

    }

}
