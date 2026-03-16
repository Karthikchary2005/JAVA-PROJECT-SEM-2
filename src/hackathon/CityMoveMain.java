package hackathon;

import java.util.*;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;

public class CityMoveMain {

    // Method to save passenger data to csv.txt
    public static void savePassengerCSV(Passenger p){

        try{

            File file = new File("csv.txt");

            // append = true -> do not overwrite
            FileWriter fw = new FileWriter(file, true);
            PrintWriter pw = new PrintWriter(fw);

            pw.println(p.id + "," + p.name + "," + p.from + "," + p.to);

            pw.close();

        }
        catch(IOException e){

            System.out.println("Error writing CSV file");
        }
    }

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        PassengerService passengerService = new PassengerService();
        RouteService routeService = new RouteService();
        BusService busService = new BusService();
        IncidentService incidentService = new IncidentService();

        Stack<String> undoStack = new Stack<>();

        // Create CSV file with header if not exists
        try{

            File file = new File("csv.txt");

            if(!file.exists()){

                FileWriter fw = new FileWriter(file);
                PrintWriter pw = new PrintWriter(fw);

                pw.println("PassengerID,Name,From,To");

                pw.close();
            }

        }
        catch(Exception e){

            System.out.println("CSV File Creation Error");
        }

        // Sample Data
        routeService.addRoute(new Route("R1",
        new String[]{"A","B","C","D"}));

        routeService.addRoute(new Route("R2",
        new String[]{"X","Y","Z"}));

        busService.addBus(new Bus(101,"R1",40));
        busService.addBus(new Bus(102,"R2",40));

        while(true){

            try{

                System.out.println("\n===== CITY MOVE SYSTEM =====");

                System.out.println("1 Passenger Management");
                System.out.println("2 Bus Management");
                System.out.println("3 Route Management");
                System.out.println("4 Boarding System");
                System.out.println("5 Traffic Incidents");
                System.out.println("6 Exit");

                System.out.print("Select Option: ");

                int choice = sc.nextInt();

                switch(choice){

                // PASSENGER MANAGEMENT
                case 1:

                    while(true){

                        System.out.println("\n----- Passenger Menu -----");

                        System.out.println("1 Add Passenger");
                        System.out.println("2 Delete Passenger");
                        System.out.println("3 Search Passenger");
                        System.out.println("4 Show All Passengers");
                        System.out.println("5 Back To Main Menu");

                        System.out.print("Select Option: ");

                        int p = sc.nextInt();

                        if(p == 1){

                            System.out.println("\nEnter Passenger ID:");
                            int id = sc.nextInt();
                            sc.nextLine();

                            System.out.println("Enter First Name:");
                            String name = sc.nextLine();

                            System.out.println("Enter From Address:");
                            String from = sc.nextLine();

                            System.out.println("Enter To Address:");
                            String to = sc.nextLine();

                            Passenger newPassenger =
                            new Passenger(id,name,from,to);

                            passengerService.addPassenger(newPassenger);

                            // Save passenger to CSV
                            savePassengerCSV(newPassenger);

                            System.out.println("Passenger Added Successfully");

                            undoStack.push("Passenger Added");
                        }

                        else if(p == 2){

                            System.out.println("Enter Passenger ID To Delete:");
                            int id = sc.nextInt();

                            passengerService.deletePassenger(id);

                            System.out.println("Passenger Deleted");

                            undoStack.push("Passenger Deleted");
                        }

                        else if(p == 3){

                            System.out.println("Enter Passenger ID To Search:");

                            Passenger pa =
                            passengerService.searchPassenger(sc.nextInt());

                            if(pa != null)
                                pa.display();
                            else
                                System.out.println("Passenger Not Found");
                        }

                        else if(p == 4){

                            passengerService.showAll();
                        }

                        else if(p == 5){

                            break;
                        }

                        else{

                            System.out.println("Invalid Option");
                        }

                    }

                    break;

                // BUS MANAGEMENT
                case 2:

                    while(true){

                        System.out.println("\n----- Bus Menu -----");

                        System.out.println("1 Show All Buses");
                        System.out.println("2 Bus Details");
                        System.out.println("3 Back");

                        System.out.print("Select Option: ");

                        int b = sc.nextInt();

                        if(b == 1){

                            busService.showAll();
                        }

                        else if(b == 2){

                            System.out.println("Enter Bus Number:");

                            busService.showBusDetails(sc.nextInt());
                        }

                        else if(b == 3){

                            break;
                        }

                        else{

                            System.out.println("Invalid Option");
                        }

                    }

                    break;

                // ROUTE MANAGEMENT
                case 3:

                    while(true){

                        System.out.println("\n----- Route Menu -----");

                        System.out.println("1 Show Routes");
                        System.out.println("2 Stop Count");
                        System.out.println("3 Most Popular Route");
                        System.out.println("4 Back");

                        System.out.print("Select Option: ");

                        int r = sc.nextInt();

                        if(r == 1){

                            routeService.showRoutes();
                        }

                        else if(r == 2){

                            System.out.println("Enter Route Code:");

                            routeService.showStopCount(sc.next());
                        }

                        else if(r == 3){

                            routeService.mostPopularRoute();
                        }

                        else if(r == 4){

                            break;
                        }

                        else{

                            System.out.println("Invalid Option");
                        }

                    }

                    break;

                // BOARDING SYSTEM
                case 4:

                    while(true){

                        System.out.println("\n----- Boarding Menu -----");

                        System.out.println("1 Add Passenger To Queue");
                        System.out.println("2 Peek Passenger");
                        System.out.println("3 Remove Passenger");
                        System.out.println("4 Back");

                        System.out.print("Select Option: ");

                        int bo = sc.nextInt();

                        if(bo == 1){

                            System.out.println("Enter Passenger ID:");

                            passengerService.addToBoarding(sc.nextInt());
                        }

                        else if(bo == 2){

                            passengerService.peekBoarding();
                        }

                        else if(bo == 3){

                            passengerService.removeBoarding();
                        }

                        else if(bo == 4){

                            break;
                        }

                        else{

                            System.out.println("Invalid Option");
                        }

                    }

                    break;

                // INCIDENT MANAGEMENT
                case 5:

                    while(true){

                        System.out.println("\n----- Incident Menu -----");

                        System.out.println("1 Report Incident");
                        System.out.println("2 Process Incident");
                        System.out.println("3 Show Incidents");
                        System.out.println("4 Back");

                        System.out.print("Select Option: ");

                        int i = sc.nextInt();

                        if(i == 1){

                            System.out.println("Enter Incident Description:");

                            sc.nextLine();
                            incidentService.report(sc.nextLine());
                        }

                        else if(i == 2){

                            incidentService.process();
                        }

                        else if(i == 3){

                            incidentService.showAll();
                        }

                        else if(i == 4){

                            break;
                        }

                        else{

                            System.out.println("Invalid Option");
                        }

                    }

                    break;

                case 6:

                    System.out.println("System Closed Successfully");
                    return;

                default:

                    System.out.println("Invalid Option");
                }

            }

            catch(Exception e){

                System.out.println("Error: Invalid Input");
                sc.nextLine();
            }

            finally{

                System.out.println("Operation Completed");
            }

        }

    }

}