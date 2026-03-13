import java.util.*;

class Reservation {
    private String guestName;
    private String roomType;

    public Reservation(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }

    public String getGuestName() {
        return guestName;
    }

    public String getRoomType() {
        return roomType;
    }
}

class InventoryService {
    private Map<String, Integer> inventory;

    public InventoryService() {
        inventory = new HashMap<>();
    }

    public void addRoomType(String type, int count) {
        inventory.put(type, count);
    }

    public boolean isAvailable(String type) {
        return inventory.getOrDefault(type, 0) > 0;
    }

    public void decrement(String type) {
        inventory.put(type, inventory.get(type) - 1);
    }

    public int getCount(String type) {
        return inventory.getOrDefault(type, 0);
    }
}

class BookingService {
    private Queue<Reservation> requestQueue;
    private InventoryService inventoryService;
    private Map<String, Set<String>> allocatedRooms;
    private Set<String> allRoomIds;

    public BookingService(Queue<Reservation> requestQueue, InventoryService inventoryService) {
        this.requestQueue = requestQueue;
        this.inventoryService = inventoryService;
        this.allocatedRooms = new HashMap<>();
        this.allRoomIds = new HashSet<>();
    }

    private String generateRoomId(String roomType) {
        String id;
        do {
            id = roomType.substring(0, 1).toUpperCase() + (100 + new Random().nextInt(900));
        } while (allRoomIds.contains(id));
        return id;
    }

    public void processBookings() {
        while (!requestQueue.isEmpty()) {
            Reservation r = requestQueue.poll();
            String type = r.getRoomType();

            if (inventoryService.isAvailable(type)) {
                String roomId = generateRoomId(type);
                allRoomIds.add(roomId);

                allocatedRooms.putIfAbsent(type, new HashSet<>());
                allocatedRooms.get(type).add(roomId);

                inventoryService.decrement(type);

                System.out.println("Reservation Confirmed");
                System.out.println("Guest: " + r.getGuestName());
                System.out.println("Room Type: " + type);
                System.out.println("Room ID: " + roomId);
                System.out.println();
            } else {
                System.out.println("Reservation Failed for " + r.getGuestName() + " (No rooms available for " + type + ")");
                System.out.println();
            }
        }
    }
}

public class UseCase6RoomAllocationService {
    public static void main(String[] args) {
        Queue<Reservation> requestQueue = new LinkedList<>();

        requestQueue.add(new Reservation("Arun", "Single"));
        requestQueue.add(new Reservation("Priya", "Double"));
        requestQueue.add(new Reservation("Rahul", "Single"));
        requestQueue.add(new Reservation("Sneha", "Suite"));

        InventoryService inventory = new InventoryService();
        inventory.addRoomType("Single", 2);
        inventory.addRoomType("Double", 1);
        inventory.addRoomType("Suite", 0);

        BookingService bookingService = new BookingService(requestQueue, inventory);
        bookingService.processBookings();
    }
}