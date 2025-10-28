package com.employ.pool_exhaution_test;
import com.adventnet.db.api.RelationalAPI;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class MySQLConnectionLoadTest {

    // If you prefer DriverManager, you can use the DRIVER_URL variant below.
    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/testdb";
    private static final String USER = "root";
    private static final String PASSWORD = "password";

    public void check() throws InterruptedException {
        int threadCount = 200; // try 50, 100, 200
        int holdMillis = 31000; // how long each thread holds the connection

        ExecutorService executor = Executors.newFixedThreadPool(threadCount);
        CountDownLatch latch = new CountDownLatch(threadCount);
        final RelationalAPI relapi = RelationalAPI.getInstance();

        for (int i = 0; i < threadCount; i++) {
            final int workerId = i;
            executor.execute(() -> {
                Connection conn = null;
                try {
                    conn = relapi.getConnection();
                    Thread.sleep(holdMillis);

                    System.out.println("[" + workerId + "] Connection opened by " + Thread.currentThread().getName());
                } catch (Exception e) {
                    System.err.println("[" + workerId + "] Failed to get/hold connection: " + e.getClass().getSimpleName() + " - " + e.getMessage());
                    e.printStackTrace();
                } finally {
                    // Always close if not null
                    if (conn != null) {
                        try {
                            conn.close();
                        } catch (SQLException se) {
                            System.err.println("[" + workerId + "] Failed to close connection: " + se.getMessage());
                        }
                    }
                    latch.countDown();
                }
            });
        }

        // Wait (block) until all workers finish or timeout
        boolean completed = latch.await(10, TimeUnit.MINUTES);
        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.MINUTES);

        System.out.println("All threads finished: " + completed);
    }
}
