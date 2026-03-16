package hackathon;

import java.util.*;

public class RouteService {

    HashMap<String,Route> routes=new HashMap<>();

    public void addRoute(Route r){
        routes.put(r.code,r);
    }

    public Route getRoute(String code){
        return routes.get(code);
    }

    public void showRoutes(){

        for(Route r:routes.values())
            r.display();
    }

    public void showStopCount(String code){

        Route r=routes.get(code);

        if(r!=null)
            System.out.println("Total Stops : "+r.getStopCount());
    }

    public void mostPopularRoute(){

        Route max=null;

        for(Route r:routes.values()){

            if(max==null || r.getPassengerCount()>max.getPassengerCount())
                max=r;
        }

        if(max!=null){

            System.out.println("Most Popular Route : "+max.code);
            System.out.println("Passengers : "+max.getPassengerCount());
        }
    }
}