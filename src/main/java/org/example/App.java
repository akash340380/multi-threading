package org.example;


public class App 
{
    public static void main( String[] args )
    {
        Thread t1 = new Thread(() -> {
            for(int i = 1; i<=5; i++)
            {
                System.out.println("From Thread 1");
            }
        });
        Thread t2 = new Thread(() -> {
            for(int i = 1; i<=5; i++)
            {
                System.out.println("From Thread 2");
            }
        });
        t1.start();
        t2.start();
    }
}
