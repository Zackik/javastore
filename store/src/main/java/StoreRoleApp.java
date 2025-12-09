import java.util.*;

public class StoreRoleApp {

    // ===== USER CLASS =====
    static class User {
        String username;
        String role; // Admin, Sales, Warehouse

        User(String username, String role) {
            this.username = username;
            this.role = role;
        }
    }

    // ===== PRODUCT CLASS =====
    static class Product {
        String id;
        String name;
        double price;
        int stock;

        Product(String id, String name, double price, int stock) {
            this.id = id;
            this.name = name;
            this.price = price;
            this.stock = stock;
        }

        @Override
        public String toString() {
            return id + " | " + name + " | " + price + " | stock: " + stock;
        }
    }

    // ===== DATA =====
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Product> products = new ArrayList<>();

    // Users sample
    static ArrayList<User> users = new ArrayList<>();

    public static void main(String[] args) {

        // Sample products
        products.add(new Product("P01", "Coca-Cola", 1.2, 20));
        products.add(new Product("P02", "Pepsi", 1.1, 15));

        // Sample user roles
        users.add(new User("admin", "Admin"));
        users.add(new User("sale1", "Sales"));
        users.add(new User("wh1", "Warehouse"));

        System.out.println("====== LOGIN ======");
        System.out.print("Enter username: ");
        String uname = sc.nextLine();

        User user = login(uname);

        if (user == null) {
            System.out.println("error account!");
            return;
        }

        System.out.println("Login Successfully! Role: " + user.role);

        switch (user.role) {
            case "Admin":
                adminMenu();
                break;
            case "Sales":
                salesMenu();
                break;
            case "Warehouse":
                warehouseMenu();
                break;
        }
    }

    // LOGIN
    static User login(String username) {
        for (User u : users) {
            if (u.username.equalsIgnoreCase(username)) {
                return u;
            }
        }
        return null;
    }

    // ===== ADMIN MENU =====
    static void adminMenu() {
        while (true) {
            System.out.println("\n=== ADMIN MENU ===");
            System.out.println("1. Check Goods");
            System.out.println("2. Add Goods");
            System.out.println("3. Delete Goods");
            System.out.println("0. Exit");
            System.out.print("Chosen: ");
            int c = Integer.parseInt(sc.nextLine());

            switch (c) {
                case 1: showProducts(); break;
                case 2: addProduct(); break;
                case 3: deleteProduct(); break;
                case 0: return;
                default: System.out.println("error chosen!");
            }
        }
    }

    // ===== SALES MENU =====
    static void salesMenu() {
        while (true) {
            System.out.println("\n=== SALES MENU ===");
            System.out.println("1. Check Goods");
            System.out.println("2. Create Goods");
            System.out.println("0. Exits");
            System.out.print("Chosen: ");
            int c = Integer.parseInt(sc.nextLine());

            switch (c) {
                case 1: showProducts(); break;
                case 2: createSaleOrder(); break;
                case 0: return;
                default: System.out.println("Error chosen!");
            }
        }
    }

    // ===== WAREHOUSE MENU =====
    static void warehouseMenu() {
        while (true) {
            System.out.println("\n=== WAREHOUSE MENU ===");
            System.out.println("1. Check Goods");
            System.out.println("2. Enter Goods in products");
            System.out.println("0. Exit");
            System.out.print("Chosen: ");
            int c = Integer.parseInt(sc.nextLine());

            switch (c) {
                case 1: showProducts(); break;
                case 2: updateStock(); break;
                case 0: return;
                default: System.out.println("Error chosen!");
            }
        }
    }

    // ===== FUNC: SHOW PRODUCTS =====
    static void showProducts() {
        System.out.println("\n--- Goods ---");
        for (Product p : products) {
            System.out.println(p);
        }
    }

    // ===== ADMIN FUNC: ADD PRODUCT =====
    static void addProduct() {
        System.out.print("Enter ID: ");
        String id = sc.nextLine();
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Cost: ");
        double price = Double.parseDouble(sc.nextLine());
        System.out.print("Quantity: ");
        int stock = Integer.parseInt(sc.nextLine());

        products.add(new Product(id, name, price, stock));
        System.out.println(">>> Adds successfully!");
    }

    // ===== ADMIN FUNC: DELETE PRODUCT =====
    static void deleteProduct() {
        System.out.print("Enter ID needs to delete: ");
        String id = sc.nextLine();

        products.removeIf(p -> p.id.equalsIgnoreCase(id));
        System.out.println(">>> Delete successfully (Needs exist).");
    }

    // ===== SALES FUNC: CREATE ORDER =====
    static void createSaleOrder() {
        System.out.println("\nGoods ");
        showProducts();

        System.out.print("Enter ID in Goods: ");
        String id = sc.nextLine();

        Product p = findProduct(id);
        if (p == null) {
            System.out.println("No exist!");
            return;
        }

        System.out.print("Enter Quantity: ");
        int qty = Integer.parseInt(sc.nextLine());

        if (qty > p.stock) {
            System.out.println("No quantity!");
            return;
        }

        p.stock -= qty;
        System.out.println(">>> Order successfully! Total: " + (p.price * qty));
    }

    // ===== WAREHOUSE FUNC: UPDATE STOCK =====
    static void updateStock() {
        System.out.print("Enter ID needs add: ");
        String id = sc.nextLine();

        Product p = findProduct(id);
        if (p == null) {
            System.out.println("Under goods!");
            return;
        }

        System.out.print("Enter quantity of order: ");
        int qty = Integer.parseInt(sc.nextLine());

        p.stock += qty;
        System.out.println(">>> Enter successfully!");
    }

    static Product findProduct(String id) {
        for (Product p : products) {
            if (p.id.equalsIgnoreCase(id)) return p;
        }
        return null;
    }
}
