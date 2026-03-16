package hackathon;
import java.util.*;

public class BusService {

    HashMap<Integer,Bus> buses=new HashMap<>();

    public void addBus(Bus b){
        buses.put(b.busNo,b);
    }

    public Bus searchBus(int no){
        return buses.get(no);
    }

    public void removeBus(int no){
        buses.remove(no);
    }

    public void showAll(){

        for(Bus b:buses.values())
            b.display();
    }

    public void showBusDetails(int no){

        Bus b=buses.get(no);

        if(b!=null)
            b.display();
        else
            System.out.println("Bus not found");
    }
}