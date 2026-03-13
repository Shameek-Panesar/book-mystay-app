import java.util.*;

class Room {
    private String type;
    private double price;
    private List<String> amenities;

    public Room(String type, double price, List<String> amenities) {
        this.type = type;
        this.price = price;
        this.amenities = amenities;
    }

    public String getType() {
        return type;
    }

    public double getPrice() {
        return price;
    }

    public List<String> getAmenities() {
        return amenities;
    }
}

class Inventory {
    private Map<String, Integer> availability;

    public Inventory() {
        availability = new HashMap<>();
    }

    public void addRoomType(String type, int count) {
        availability.put(type, count);
    }

    public int getAvailability(String type) {
        return availability.getOrDefault(type, 0);
    }

    public Map<String, Integer> getAllAvailability() {
        return availability;
    }
}

class SearchService {
    private Inventory inventory;
    private Map<String, Room> roomCatalog;

    public SearchService(Inventory inventory, Map<String, Room> roomCatalog) {
        this.inventory = inventory;
        this.roomCatalog = roomCatalog;
    }

    public void searchAvailableRooms() {
        Map<String, Integer> data = inventory.getAllAvailability();

        for (String type : data.keySet()) {
            int count = data.get(type);

            if (count > 0 && roomCatalog.containsKey(type)) {
                Room room = roomCatalog.get(type);

                System.out.println("Room Type: " + room.getType());
                System.out.println("Price: " + room.getPrice());
                System.out.println("Amenities: " + room.getAmenities());
                System.out.println("Available Rooms: " + count);
                System.out.println();
            }
        }
    }
}

public class UseCase4RoomSearch {
    public static void main(String[] args) {
        Room single = new Room("Single", 2500, Arrays.asList("WiFi", "TV"));
        Room doubleRoom = new Room("Double", 4000, Arrays.asList("WiFi", "TV", "Mini Bar"));
        Room suite = new Room("Suite", 7000, Arrays.asList("WiFi", "TV", "Mini Bar", "Balcony"));

        Map<String, Room> catalog = new HashMap<>();
        catalog.put(single.getType(), single);
        catalog.put(doubleRoom.getType(), doubleRoom);
        catalog.put(suite.getType(), suite);

        Inventory inventory = new Inventory();
        inventory.addRoomType("Single", 3);
        inventory.addRoomType("Double", 0);
        inventory.addRoomType("Suite", 2);

        SearchService searchService = new SearchService(inventory, catalog);
        searchService.searchAvailableRooms();
    }
}