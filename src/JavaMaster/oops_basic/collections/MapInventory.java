package JavaMaster.oops_basic.collections;

import java.util.HashMap;/*
✅ Day 2: HashMap Inventory
Model a Store with product name → stock

Add/update/retrieve quantities

Iterate through map entries
 */
import java.util.Map;

class InventoryManager {
    private HashMap<String, Integer> inventory = new HashMap<>();

    public void addProduct(String name, int quantity) {
        inventory.put(name, inventory.getOrDefault(name, 0) + quantity);
    }

    public int getStock(String name) {
        return inventory.getOrDefault(name, 0);
    }

    public void printInventory() {
        System.out.println("Current Inventory:");
        for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue() + " units");
        }
    }
}
public class MapInventory {

    public static void main(String[] args) {
        InventoryManager manager = new InventoryManager();
        manager.addProduct("Apple", 50);
        manager.addProduct("Milk", 20);
        manager.addProduct("Bread", 30);
        manager.addProduct("Milk", 10); // updating existing

        manager.printInventory();
        System.out.println("Stock of Apple: " + manager.getStock("Apple"));
    }
}
