package rs.ac.uns.ftn.db.jdbc.marketing.main;

import rs.ac.uns.ftn.db.jdbc.marketing.connection.ConnectionUtil_HikariCP;
import rs.ac.uns.ftn.db.jdbc.marketing.dao.impl.ReportDAOImpl;
import rs.ac.uns.ftn.db.jdbc.marketing.model.Activity;

import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class BaselineConcurrencyTest {

    private static final int CLIENTS = 10;
    private static final int REQUESTS = 100;
    private static final double AMOUNT = 100.0;

    public static void main(String[] args) throws Exception {

        ExecutorService executor =
                Executors.newFixedThreadPool(CLIENTS);

        List<Double> latencies =
                Collections.synchronizedList(new ArrayList<>());

        AtomicInteger successful = new AtomicInteger();
        AtomicInteger failed = new AtomicInteger();

        CountDownLatch start = new CountDownLatch(1);

        List<Future<?>> futures = new ArrayList<>();

        // Initialize the connection pool before measuring.
        try (var connection =
                     ConnectionUtil_HikariCP.getConnection()) {
            System.out.println("Database connection established.");
        }

        System.out.println("=== BASELINE CONCURRENCY TEST ===");
        System.out.println("Concurrent clients: " + CLIENTS);
        System.out.println("Total requests: " + REQUESTS);
        System.out.println("Connection pool size: 5");

        for (int i = 0; i < REQUESTS; i++) {

            final int activityId = 10000 + i;
            final int fundId = (i % 2) + 1;

            futures.add(executor.submit(() -> {

                start.await();

                Activity activity = new Activity(
                        activityId,
                        "NOT STARTED",
                        null,
                        LocalDate.now(),
                        "DIGITAL",
                        2
                );

                ReportDAOImpl dao = new ReportDAOImpl();

                long begin = System.nanoTime();

                try {
                    boolean result =
                            dao.createActivityWithPaymentTx(
                                    activity, fundId, AMOUNT
                            );

                    if (result) {
                        successful.incrementAndGet();
                    } else {
                        failed.incrementAndGet();
                    }

                } catch (Exception e) {
                    failed.incrementAndGet();
                    System.out.println(e.getMessage());

                } finally {
                    latencies.add(
                            (System.nanoTime() - begin) / 1_000_000.0
                    );
                }

                return null;
            }));
        }

        long testStart = System.nanoTime();

        start.countDown();

        for (Future<?> future : futures) {
            future.get();
        }

        double duration =
                (System.nanoTime() - testStart) / 1_000_000_000.0;

        executor.shutdown();

        Collections.sort(latencies);

        double average = latencies.stream()
                .mapToDouble(Double::doubleValue)
                .average()
                .orElse(0);

        double p95 = latencies.get(
                (int) Math.ceil(latencies.size() * 0.95) - 1
        );

        System.out.println("\n=== TEST RESULTS ===");

        System.out.println("Successful: " + successful.get());
        System.out.println("Failed: " + failed.get());

        System.out.printf("Duration: %.2f seconds%n", duration);
        System.out.printf("Average latency: %.2f ms%n", average);
        System.out.printf("P95 latency: %.2f ms%n", p95);

        System.out.printf(
                "Request throughput: %.2f requests/sec%n",
                REQUESTS / duration
        );

        System.out.printf(
                "Successful throughput: %.2f transactions/sec%n",
                successful.get() / duration
        );

        ConnectionUtil_HikariCP.closeDataSource();
    }
}