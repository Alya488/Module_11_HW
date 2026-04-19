import java.util.*;

abstract class User {
    protected int id;
    protected String name;

    public User(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

class Client extends User {
    public Client(int id, String name) {
        super(id, name);
    }
}

class Administrator extends User {
    public Administrator(int id, String name) {
        super(id, name);
    }

    public void log(String action) {
        System.out.println("Admin " + name + action);
    }
}

class Product {
    private String title;
    private double price;

    public Product(String title, double price) {
        this.title = title;
        this.price = price;
    }

    public double getPrice() { return price; }
}

class Order {
    private Client client;
    private List<Product> items = new ArrayList<>();
    private double total;

    public Order(Client client) {
        this.client = client;
    }

    public void add(Product p) {
        items.add(p);
        total += p.getPrice();
    }

    public void checkout() {
        System.out.println("Order for " + client.name + total);
    }
}

class Payment {
    public void process(double amount) {
        System.out.println("Paid: " + amount);
    }
}

class Delivery {
    public void ship() {
        System.out.println("Shipped.");
    }
}

public class Сlass_diagram {
    public static void main(String[] args) {
        Administrator admin = new Administrator(1, "Tony Stark");
        Client client = new Client(101, "Peter Parker");

        admin.log("Update");

        Product tech = new Product("AI Module", 1500.0);
        Order order = new Order(client);
        order.add(tech);
        order.checkout();

        new Payment().process(1500.0);
        new Delivery().ship();
    }
}

