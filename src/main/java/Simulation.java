import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.locks.ReentrantLock;

public class Simulation {

    // Runs one test and returns {oversold, orphaned, throughput, avgLatencyMs, timeouts}
    public static double[] runOnce(int numThreads, int phase, int numTickets, long timeoutMs)
            throws InterruptedException {
        Database db = new Database(numTickets, numThreads);   // fresh data every run
        ReentrantLock lock = new ReentrantLock();             // only used in Phase 2
        CountDownLatch startGun = new CountDownLatch(1);      // holds every thread at the start line
        String[] outcomes = new String[numThreads];           // result of each customer
        long[] latencyNs = new long[numThreads];              // response time of each customer

        List<Thread> threads = new ArrayList<>();
        for (int i = 0; i < numThreads; i++) {
            final int idx = i;
            Thread t = new Thread(() -> {
                Random rng = new Random();
                Customer customer = db.getCustomers().get(idx + 1);
                try {
                    startGun.await();                         // wait for the start signal
                } catch (InterruptedException e) {
                    return;
                }
                long start = System.nanoTime();
                outcomes[idx] = (phase == 1)
                        ? TicketService.purchase(db, customer, rng)
                        : TicketService.purchaseWithLock(db, customer, rng, lock, timeoutMs);
                latencyNs[idx] = System.nanoTime() - start;
            });
            threads.add(t);
            t.start();
        }

        long wallStart = System.nanoTime();
        startGun.countDown();                                 // GO: release all threads at once
        for (Thread t : threads) {
            t.join();                                         // wait for every customer to finish
        }
        double elapsedSec = (System.nanoTime() - wallStart) / 1e9;

        // Count results
        int committed = 0, timeouts = 0;
        for (String o : outcomes) {
            if ("committed".equals(o)) committed++;
            if ("timeout".equals(o)) timeouts++;
        }

        // Data accuracy
        int orders = db.getOrders().size();
        int oversold = Math.max(0, orders - numTickets);       // orders beyond the inventory
        Set<Integer> linked = new HashSet<>();                 // order ids that a ticket points to
        for (Ticket t : db.getTickets().values()) {
            if (t.getOrder_id() != null) linked.add(t.getOrder_id());
        }
        int orphaned = 0;                                      // orders no ticket points to
        for (Integer id : db.getOrders().keySet()) {
            if (!linked.contains(id)) orphaned++;
        }

        // Throughput and latency
        double throughput = committed / elapsedSec;            // successful txn per second
        long totalNs = 0;
        for (long l : latencyNs) totalNs += l;
        double avgLatencyMs = totalNs / (double) numThreads / 1_000_000;

        return new double[]{oversold, orphaned, throughput, avgLatencyMs, timeouts};
    }
}