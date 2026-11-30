/**
 * Name:        Aslıhan Aydın
 * Student ID:  230446017
 * Date:        06.10.2026
 */
package game.inventory;

public class Inventory {
    // sabıt dızı
    private Item[] items = new Item[10];
    private int count = 0;

    // urun
    public void addItem(Item item) {
        if (count < items.length) {
            items[count++] = item;
        } else {
            System.out.println("Inventory is full!");
        }
    }


    public void displayAll() {
        System.out.println("--- Inventory Listing ---");
        for (int i = 0; i < count; i++) {
            Item item = items[i];
            System.out.printf("%-15s | %-9s | Stock: %d%n", item.getName(), item.getGenre(), item.getStockCount());
        }
    }

    //serıno

    public void auditSerialCodes() {
        System.out.println("--- Serial Code Audit ---");
        for (int i = 0; i < count; i++) {
            Item item = items[i];
            System.out.printf("%-15s -> %s%n", item.getName(), item.getSerialCode());
        }
    }
}