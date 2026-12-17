import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class Database {
    private Map<Integer, Customer> customers = new ConcurrentHashMap<>();
    private Map<Integer, Ticket> tickets = new ConcurrentHashMap<>();
    private Map<Integer, Order> orders = new ConcurrentHashMap<>();
    private AtomicInteger nextOrderId = new AtomicInteger(1);

    public Database(int numTickets, int numCustomers) {
        for (int i = 1; i <= numTickets; i++) {
            Ticket t = new Ticket(i, 1, i, null, null, "Floor", 449.0, "available");
            tickets.put(i, t);
        }
        for (int i = 1; i <= numCustomers; i++) {
            Customer c = new Customer(i, "Andrew", "Goldman");
            customers.put(i, c);
        }
    }

    public Map<Integer, Customer> getCustomers() {
        return customers;
    }

    public Map<Integer, Ticket> getTickets() {
        return tickets;
    }

    public Map<Integer, Order> getOrders() {
        return orders;
    }

    public AtomicInteger getNextOrderId() {
        return nextOrderId;
    }
}
