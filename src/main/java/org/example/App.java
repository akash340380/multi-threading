package org.example;


public class App {
    public static void main(String[] args) {

        int n = 10;
        Factorial factorial = new Factorial();
        long startTime = System.currentTimeMillis();

        /*for (int i = 1; i <= n; i++) {
            int result = factorial.calcFact(i);
            System.out.println("Factorial of " + i + " is: " + result);
        }
        */

        // Create an array to hold Thread objects for each factorial calculation
        Thread[] threads = new Thread[n];

// Loop to create and start threads for calculating factorials from 1 to 10
        for (int i = 1; i <= 10; i++) {
            // 'finalI' is used to capture the current value of 'i' for the lambda expression
            int finalI = i;
            // Create a new thread that calculates the factorial of 'finalI' and prints the result
            threads[i - 1] = new Thread(() -> {
                int result = factorial.calcFact(finalI);
                System.out.println("Factorial of " + finalI + " is: " + result);
            });
            // Start the thread immediately after creation
            threads[i - 1].start();
        }

// Wait for all threads to finish execution before proceeding
        for (Thread thread : threads) {
            try {
                thread.join(); // Ensures the main thread waits for each thread to complete
            } catch (InterruptedException e) {
                e.printStackTrace(); // Handle interruption during join
            }
        }

// Record the end time after all threads have finished
        long endTime = System.currentTimeMillis();
        long totalTime = endTime - startTime;
        System.out.println("Total time taken: " + totalTime + " milliseconds");
    }
}

