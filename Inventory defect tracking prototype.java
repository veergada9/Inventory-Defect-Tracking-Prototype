import java.util.*;

// Item class
class Item {
    private int id;
    private String name;
    private int quantity;

    public Item(int id, String name, int quantity) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Name: " + name + " | Quantity: " + quantity;
    }
}

// Defect class
class Defect {
    private Item item;
    private int defectiveQuantity;
    private String reason;

    public Defect(Item item, int defectiveQuantity, String reason) {
        this.item = item;
        this.defectiveQuantity = defectiveQuantity;
        this.reason = reason;
    }

    @Override
    public String toString() {
        return "Defect -> Item: " + item.getName() +
                " | Defective Qty: " + defectiveQuantity +
                " | Reason: " + reason;
    }
}

// InventoryManager class
class InventoryManager {
    private List<Item> items = new ArrayList<>();
    private List<Defect> defects = new ArrayList<>();

    public void addItem(Item item) {
        items.add(item);
    }

    public void reportDefect(Defect defect) {
        defects.add(defect);
    }

    public List<Item> getItems() {
        return items;
    }

    public List<Defect> getDefects() {
        return defects;
    }

    public Item findItemById(int id) {
        for (Item item : items) {
            if (item.getId() == id)
                return item;
        }
        return null;
    }
}

// ReportGenerator class
class ReportGenerator {
    public void generateReport(List<Defect> defects) {
        System.out.println("\n--- Defect Summary Report ---");
        if (defects.isEmpty()) {
            System.out.println("No defects reported.");
        } else {
            for (Defect defect : defects) {
                System.out.println(defect);
            }
        }
    }
}

// Main Application
public class MainApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        InventoryManager manager = new InventoryManager();
        ReportGenerator reportGen = new ReportGenerator();

        int choice;
        do {
            System.out.println("\n=== Inventory Defect Tracking System ===");
            System.out.println("1. Add Item");
            System.out.println("2. View Items");
            System.out.println("3. Report Defect");
            System.out.println("4. View Defect Reports");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Item ID: ");
                    int id = sc.nextInt();
                    sc.nextLine(); // consume newline
                    System.out.print("Enter Item Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Quantity: ");
                    int qty = sc.nextInt();
                    manager.addItem(new Item(id, name, qty));
                    System.out.println("✅ Item added successfully!");
                    break;

                case 2:
                    System.out.println("\n--- Inventory Items ---");
                    if (manager.getItems().isEmpty()) {
                        System.out.println("No items available.");
                    } else {
                        for (Item item : manager.getItems()) {
                            System.out.println(item);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Item ID to report defect: ");
                    int defectId = sc.nextInt();
                    Item found = manager.findItemById(defectId);
                    if (found == null) {
                        System.out.println("❌ Item not found!");
                    } else {
                        System.out.print("Enter defective quantity: ");
                        int defQty = sc.nextInt();
                        sc.nextLine(); // consume newline
                        System.out.print("Enter reason: ");
                        String reason = sc.nextLine();
                        manager.reportDefect(new Defect(found, defQty, reason));
                        System.out.println("✅ Defect reported successfully!");
                    }
                    break;

                case 4:
                    reportGen.generateReport(manager.getDefects());
                    break;

                case 5:
                    System.out.println("Exiting system... Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 5);

        sc.close();
    }
}
