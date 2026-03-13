import java.util.HashMap;
import java.util.Map;

class RoomInventory {

    private HashMap<String, Integer> inventory;

    public RoomInventory() {
        inventory = new HashMap<>();
    }

    public void registerRoomType(String roomType, int count) {
        inventory.put(roomType, count);
    }

    public int getAvailability(String roomType) {
        return inventory.getOrDefault(roomType, 0);
    }

    public void updateAvailability(String roomType, int count) {
        inventory.put(roomType, count);
    }

    public void displayInventory() {
        for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
            System.out.println(entry.getKey() + " Available: " + entry.getValue());
        }
    }
}

public class UseCase3InventorySetup {

    public static void main(String[] args) {

        RoomInventory inventory = new RoomInventory();

        inventory.registerRoomType("Single Room", 10);
        inventory.registerRoomType("Double Room", 6);
        inventory.registerRoomType("Suite Room", 3);

        System.out.println("Book My Stay - Hotel Booking System v3.1");
        System.out.println();

        inventory.displayInventory();

        System.out.println();
        inventory.updateAvailability("Single Room", 8);

        System.out.println("Updated Inventory");
        inventory.displayInventory();
    }
}