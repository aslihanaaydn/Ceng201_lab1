/**
 * Name:        Aslıhan Aydın
 * Student ID:  230446017
 * Date:        06.10.2026
 */
import game.inventory.Item;
import game.inventory.Inventory;

public class GameShop {
    public static void main(String[] args) {
        Inventory inventory = new Inventory();

        //urun
        Item item1 = new Item("Galaxy Racer", "Racing", 12, "GR-4421");
        Item item2 = new Item("Shadow Realm", "RPG", 5, "SR-8873");
        Item item3 = new Item("Pixel Legends", "Strategy", 3, "PL-0091");

        // envanter
        inventory.addItem(item1);
        inventory.addItem(item2);
        inventory.addItem(item3);

        // lıste
        inventory.displayAll();
        System.out.println();

        // stok
        item1.sell(4);
        item2.sell(6);
        System.out.println();

        //guncel lıste
        inventory.displayAll();
        System.out.println();


        inventory.auditSerialCodes();


    }
}
