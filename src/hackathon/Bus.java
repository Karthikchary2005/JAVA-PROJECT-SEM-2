package hackathon;

public class Bus {

    int busNo;
    String routeCode;
    int capacity;
    int occupancy;

    public Bus(int busNo,String routeCode,int capacity){

        this.busNo=busNo;
        this.routeCode=routeCode;
        this.capacity=capacity;
        occupancy=0;
    }

    public void boardPassenger(){

        if(occupancy<capacity)
            occupancy++;
        else
            System.out.println("Bus Full");
    }

    public void removePassenger(){

        if(occupancy>0)
            occupancy--;
    }

    public int getAvailableSeats(){
        return capacity-occupancy;
    }

    public void display(){

        System.out.println("-----------------------");
        System.out.println("Bus Number : "+busNo);
        System.out.println("Route      : "+routeCode);
        System.out.println("Capacity   : "+capacity);
        System.out.println("Occupied   : "+occupancy);
        System.out.println("Available  : "+getAvailableSeats());
    }
}