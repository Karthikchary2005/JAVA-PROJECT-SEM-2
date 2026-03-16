package hackathon;
public class Passenger {

    int id;
    String name;
    String from;
    String to;

    public Passenger(int id,String name,String from,String to){
        this.id=id;
        this.name=name;
        this.from=from;
        this.to=to;
    }

    public int getId(){
        return id;
    }

    public String getFrom(){
        return from;
    }

    public String getTo(){
        return to;
    }

    public void updateName(String name){
        this.name=name;
    }

    public void updateRoute(String from,String to){
        this.from=from;
        this.to=to;
    }

    public void display(){

        System.out.println("-----------------------");
        System.out.println("Passenger ID : "+id);
        System.out.println("Name         : "+name);
        System.out.println("From         : "+from);
        System.out.println("To           : "+to);
    }
}