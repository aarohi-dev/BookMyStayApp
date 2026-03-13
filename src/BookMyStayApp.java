import java.util.HashMap;
import java.util.Map;

abstract class Room {
    protected String type;
    protected int beds;
    protected int size;
    protected double price;

    public Room(String type,int beds,int size,double price){
        this.type=type;
        this.beds=beds;
        this.size=size;
        this.price=price;
    }

    public String getType(){
        return type;
    }

    public void displayDetails(){
        System.out.println("Room Type: "+type);
        System.out.println("Beds: "+beds);
        System.out.println("Size: "+size+" sq ft");
        System.out.println("Price: $"+price);
    }
}

class SingleRoom extends Room{
    public SingleRoom(){
        super("Single",1,200,100);
    }
}

class DoubleRoom extends Room{
    public DoubleRoom(){
        super("Double",2,350,180);
    }
}

class SuiteRoom extends Room{
    public SuiteRoom(){
        super("Suite",3,600,350);
    }
}

class RoomInventory{
    private HashMap<String,Integer> inventory;

    public RoomInventory(){
        inventory=new HashMap<>();
        inventory.put("Single",10);
        inventory.put("Double",7);
        inventory.put("Suite",0);
    }

    public int getAvailability(String type){
        return inventory.getOrDefault(type,0);
    }

    public Map<String,Integer> getAllInventory(){
        return inventory;
    }
}

class RoomSearchService{
    private RoomInventory inventory;
    private HashMap<String,Room> rooms;

    public RoomSearchService(RoomInventory inventory){
        this.inventory=inventory;
        rooms=new HashMap<>();
        rooms.put("Single",new SingleRoom());
        rooms.put("Double",new DoubleRoom());
        rooms.put("Suite",new SuiteRoom());
    }

    public void searchAvailableRooms(){
        for(String type:rooms.keySet()){
            int available=inventory.getAvailability(type);
            if(available>0){
                Room room=rooms.get(type);
                room.displayDetails();
                System.out.println("Available: "+available);
                System.out.println();
            }
        }
    }
}

public class UseCase4RoomSearch{
    public static void main(String[] args){
        RoomInventory inventory=new RoomInventory();
        RoomSearchService searchService=new RoomSearchService(inventory);
        System.out.println("Available Rooms\n");
        searchService.searchAvailableRooms();
    }
}