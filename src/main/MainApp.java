package main;

import java.time.LocalDateTime;
import java.util.*;

import dao.FoodDAO;
import dao.OrderDAO;
import model.FoodItem;
import model.Order;
import model.Invoice;
import service.BillGenerator;

public class MainApp {

    static Scanner sc = new Scanner(System.in);
    static FoodDAO foodDAO = new FoodDAO();
    static OrderDAO orderDAO = new OrderDAO();
    static BillGenerator billGen = new BillGenerator();

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n===== QUICKBITE MENU =====");
            System.out.println("1. Add Food Item");
            System.out.println("2. View All Food Items");
            System.out.println("3. Search by Category");
            System.out.println("4. Place Order");
            System.out.println("5. View Orders");
            System.out.println("6. Update Order Status");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addFood();
                    break;

                case 2:
                    viewFood();
                    break;

                case 3:
                    searchFood();
                    break;

                case 4:
                    placeOrder();
                    break;

                case 5:
                    viewOrders();
                    break;

                case 6:
                    updateStatus();
                    break;

                case 7:
                    System.out.println("Exiting...");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // Add Food
    public static void addFood() {

        sc.nextLine();

        System.out.print("Enter name: ");
        String name = sc.nextLine();

        System.out.print("Enter category: ");
        String category = sc.nextLine();

        System.out.print("Enter price: ");
        double price = sc.nextDouble();

        System.out.print("Enter quantity: ");
        int quantity = sc.nextInt();

        FoodItem item = new FoodItem(0, name, category, price, quantity);
        foodDAO.addFoodItem(item);
    }

    // View Food (UPDATED TABLE FORMAT)
    public static void viewFood() {

        List<FoodItem> list = foodDAO.getAllFoodItems();

        if (list.isEmpty()) {
            System.out.println("No food items available!");
            return;
        }

        System.out.println("\n======================================================================");
        System.out.printf("%-5s %-20s %-20s %-10s %-20s\n",
                "ID", "Name", "Category", "Price", "Quantity Available");
        System.out.println("======================================================================");

        for (FoodItem f : list) {
            System.out.printf("%-5d %-20s %-20s ₹%-9.2f %-20d\n",
                    f.getId(),
                    f.getName(),
                    f.getCategory(),
                    f.getPrice(),
                    f.getQuantity());
        }

        System.out.println("======================================================================");
    }

    // Search Food
    public static void searchFood() {

        sc.nextLine();
        System.out.print("Enter category: ");
        String category = sc.nextLine();

        List<FoodItem> list = foodDAO.getFoodByCategory(category);

        if (list.isEmpty()) {
            System.out.println("No items found in this category!");
            return;
        }

        for (FoodItem f : list) {
            System.out.println(f.getName() + " | ₹" + f.getPrice());
        }
    }

    // Place Order
    public static void placeOrder() {

        viewFood(); // 👈 shows menu before ordering

        sc.nextLine();

        System.out.print("Enter customer name: ");
        String name = sc.nextLine();

        System.out.print("Enter address: ");
        String address = sc.nextLine();

        Map<Integer, Integer> items = new HashMap<>();

        while (true) {
            System.out.print("Enter food ID (0 to stop): ");
            int id = sc.nextInt();

            if (id == 0) break;

            System.out.print("Enter quantity: ");
            int qty = sc.nextInt();

            items.put(id, qty);
        }

        Order order = new Order(0, name, address, "Pending", LocalDateTime.now());
        int orderId = orderDAO.placeOrder(order, items);

        // Generate bill
        List<FoodItem> orderedItems = new ArrayList<>();
        List<FoodItem> allItems = foodDAO.getAllFoodItems();

        for (FoodItem f : allItems) {
            if (items.containsKey(f.getId())) {
                f.setQuantity(items.get(f.getId()));
                orderedItems.add(f);
            }
        }

        Invoice invoice = billGen.generateBill(orderId, orderedItems);
        billGen.printBill(invoice);
    }

    // View Orders
    public static void viewOrders() {

        List<Order> list = orderDAO.getAllOrders();

        for (Order o : list) {
            System.out.println(o.getOrderId() + " | " + o.getCustomerName() +
                    " | " + o.getStatus());
        }
    }

    // Update Status
    public static void updateStatus() {

        System.out.print("Enter Order ID: ");
        int id = sc.nextInt();

        sc.nextLine();
        System.out.print("Enter new status: ");
        String status = sc.nextLine();

        orderDAO.updateStatus(id, status);
    }
}