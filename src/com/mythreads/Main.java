/**
 *  Java program to create and start threads.
 */

package com.mythreads;

import java.util.Currency;

/**
 * Main class.
 */
public class Main {
    public static void main(String[] args) {

        // Creating threads.
        Thread t1 = new Thread(new MyThread());
        t1.setName("Thread-1");
        Thread t2 = new Thread(new MyThread());
        t2.setName("Thread-2");

        // Starting threads.
        t1.start();
        t2.start();

    }
}

class MyThread implements Runnable {

    @Override
    public void run() {
        System.out.println("Thread " + Thread.currentThread().getName() + " is running.");
    }
}
