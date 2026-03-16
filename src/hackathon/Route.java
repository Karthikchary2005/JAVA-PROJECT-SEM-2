package hackathon;
public class Route {

    String code;
    String[] stops;
    int passengerCount=0;

    public Route(String code,String[] stops){
        this.code=code;
        this.stops=stops;
    }

    public int getStopCount(){
        return stops.length;
    }

    public void addPassenger(){
        passengerCount++;
    }

    public void removePassenger(){
        if(passengerCount>0)
            passengerCount--;
    }

    public int getPassengerCount(){
        return passengerCount;
    }

    public void display(){

        System.out.println("Route Code : "+code);

        System.out.println("Stops:");

        for(String s:stops)
            System.out.println(" - "+s);

        System.out.println("Total Stops : "+getStopCount());
        System.out.println("Passengers  : "+passengerCount);
    }
}