package hackathon;

import java.util.*;

public class PassengerService {

    HashMap<Integer,Passenger> passengers=new HashMap<>();
    Queue<Passenger> boardingQueue=new LinkedList<>();

    public void addPassenger(Passenger p){
        passengers.put(p.getId(),p);
    }

    public void deletePassenger(int id){
        passengers.remove(id);
    }

    public Passenger searchPassenger(int id){
        return passengers.get(id);
    }

    public void updatePassenger(int id,String name){
        Passenger p=passengers.get(id);
        if(p!=null)
            p.updateName(name);
    }

    public void showAll(){

        if(passengers.isEmpty()){
            System.out.println("No passengers");
            return;
        }

        for(Passenger p:passengers.values())
            p.display();
    }

    public void addToBoarding(int id){

        Passenger p=passengers.get(id);

        if(p!=null)
            boardingQueue.add(p);
        else
            System.out.println("Passenger not found");
    }

    public void removeBoarding(){

        Passenger p=boardingQueue.poll();

        if(p!=null)
            System.out.println("Boarded Passenger : "+p.name);
        else
            System.out.println("Queue empty");
    }

    public void peekBoarding(){

        Passenger p=boardingQueue.peek();

        if(p!=null)
            p.display();
        else
            System.out.println("Queue empty");
    }

    public int getPassengerCount(){
        return passengers.size();
    }
}