import java.util.Random;
import java.util.concurrent.locks.ReentrantLock;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        /***      // No locks
         System.out.println("No locks \n");
         Random rng = new Random();
         Database db = new Database(5, 10);
         for (int i = 1; i <= 7; i++) {
         System.out.println("Customer " + i + ": "
         + TicketService.purchase(db, db.getCustomers().get(i), rng));
         }
         System.out.println("\nWith locks \n");
         Database db2 = new Database(5, 10);
         ReentrantLock lock = new ReentrantLock();
         for (int i = 1; i < 7; i++) {
         System.out.println("Customer " + i + ": " + TicketService.purchaseWithLock(db2, db2.getCustomers().get(i), rng, lock, 2000));

         }
         ***/

        int[] threadCounts = {10, 100, 1000};
        int numTickets = 5;      // small inventory so contention is obvious
        long timeoutMs = 2000;   // Phase 2 lock timeout
        int reps = 5;            // runs per configuration, averaged

        for (int n : threadCounts) {
            Simulation.runOnce(n, 1, 5, 2000);
            Simulation.runOnce(n, 2, 5, 2000);
        }

        System.out.println("threads,phase,oversold,orphaned,throughput_tps,avg_latency_ms,timeouts");
        for (int n : threadCounts) {
            for (int phase = 1; phase <= 2; phase++) {
                double[] sum = new double[5];
                for (int r = 0; r < reps; r++) {
                    double[] res = Simulation.runOnce(n, phase, numTickets, timeoutMs);
                    for (int k = 0; k < 5; k++) sum[k] += res[k];
                }
                System.out.printf("%d,%d,%.1f,%.1f,%.1f,%.1f,%.1f%n", n, phase,
                        sum[0] / reps, sum[1] / reps, sum[2] / reps, sum[3] / reps, sum[4] / reps);
            }
        }
    }
}