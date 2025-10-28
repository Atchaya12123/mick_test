package com.employ.pool_exhaution_test;

import com.employ.relapitest.RelApiEmpDetails;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class EmployeeDetails {

    RelApiEmpDetails relapiEmpDetails = new RelApiEmpDetails();

    public void exhaustTest(){

        ExecutorService executor = Executors.newFixedThreadPool(150);
        for (int i = 1; i <= 150; i++) {
            int taskId = i;
            int finalI = i;
            executor.submit(() -> {

                try {
                    relapiEmpDetails.relApiImpl();
                } catch (Exception e) {

                    e.printStackTrace();
                    System.out.println("Exception Caught at Test: " + e.getMessage());
                    System.out.println("Last executed task: " + finalI);
                }

                System.out.println("Task " + taskId + " completed!");
            });
        }

        executor.shutdown();
    }


}
