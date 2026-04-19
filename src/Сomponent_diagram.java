import java.util.*;

interface Routing {
    String getPath(String addr);
}

interface Courier {
    void sync(int id);
}

class Warehouse {
    private int stock = 10;

    public boolean reserve() {
        if (stock > 0) {
            stock--;
            System.out.println("Warehouse: Reserved.");
            return true;
        }
        return false;
    }
}

class Router implements Routing {
    public String getPath(String addr) {
        return "Fastest route to " + addr;
    }
}

class CourierService implements Courier {
    public void sync(int id) {
        System.out.println("External API:" + id);
    }
}

class Backend {
    private Warehouse wh;
    private Routing route;
    private Courier courier;

    public Backend(Warehouse wh, Routing r, Courier c) {
        this.wh = wh;
        this.route = r;
        this.courier = c;
    }

    public void process(int id, String user, String addr) {
        System.out.println("Admin Draco Malfoy: Processing order for " + user);
        if (wh.reserve()) {
            System.out.println("Route: " + route.getPath(addr));
            courier.sync(id);
            System.out.println("Status: Success.");
        }
    }
}

public class Сomponent_diagram {
    public static void main(String[] args) {
        Warehouse wh = new Warehouse();
        Routing r = new Router();
        Courier c = new CourierService();

        Backend system = new Backend(wh, r, c);
        system.process(777, "Hermione Granger", "Hogwarts");
    }
}


