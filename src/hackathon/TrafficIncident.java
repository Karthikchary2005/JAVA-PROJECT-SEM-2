package hackathon;
public class TrafficIncident {

    int id;
    String description;

    public TrafficIncident(int id,String desc){
        this.id=id;
        this.description=desc;
    }

    public void display(){
        System.out.println("Incident : "+description);
    }
}