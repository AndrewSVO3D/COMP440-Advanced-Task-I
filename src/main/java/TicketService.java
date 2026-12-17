import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

public class TicketService {
    public static String purchase(Database db, Customer customer, Random rng) {
        List<Ticket> available = new ArrayList<>(); // make a new array list for the tickets we are checking
        for (Ticket t : db.getTickets().values()) { // loop through each ticket
            if (t.getStatus().equals("available")) { // check ticket status to see if it's available
                available.add(t); // if it is then add it to the list
            }
        }
        Ticket ticket = available.isEmpty() ? null : available.get(rng.nextInt(available.size())); // check list of available tickets to see if empty (sold out) or if we have at least one ticket left
        try {
            Thread.sleep(10); // sleep for 10 miliseconds
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt(); // interrupt current thread
        }
        if (ticket == null) { // no ticket was found, return sold out.
            return "sold_out";
        }
        int orderId = db.getNextOrderId().getAndIncrement(); // get the current ID and +1 for the next order
        Order order = new Order(orderId, customer.getCustomer_id(), // create new order
                LocalDateTime.now(), ticket.getPrice(), "confirmed");
        db.getOrders().put(orderId, order); // put order into Map (committing)
        ticket.setStatus("sold"); // set status to sold
        ticket.setOrder_id(orderId); // set the order ID
        return "committed";
    }

    public static String purchaseWithLock(Database db, Customer customer, Random rng, ReentrantLock lock, long timeoutMs) {
        try {
            if (!lock.tryLock(timeoutMs, TimeUnit.MILLISECONDS)) { // wait until passed in amount of miliseconds before timing out
                return "timeout";
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return "timeout";
        }
        try {
            return purchase(db, customer, rng);
        } finally {
            lock.unlock();
        }

    }
}
