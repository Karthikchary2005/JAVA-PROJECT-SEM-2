package hackathon;
import java.util.*;

public class IncidentService {

    Queue<TrafficIncident> incidents=new LinkedList<>();

    public void report(String desc){
        incidents.add(new TrafficIncident(1,desc));
    }

    public void process(){

        TrafficIncident t=incidents.poll();

        if(t!=null)
            t.display();
        else
            System.out.println("No incidents");
    }

    public void showAll(){

        for(TrafficIncident t:incidents)
            t.display();
    }
}