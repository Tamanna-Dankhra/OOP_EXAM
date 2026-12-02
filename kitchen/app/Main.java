
package kitchen.app;

import kitchen.model.*;

public class Main {

    public static void main(String[] args) {

        DaySales sales = new DaySales();

        Counter[] counters = new Counter[2];

        counters[0] = new DineInCounter(
            new String[]{"Pizza", "Soup", "Sushi", "Pasta"},
            sales
        );

        counters[1] = new OnlineCounter(
            new String[]{"Soup", "Pasta", "Burger", "Pizza"},
            sales
        );

        Thread[] threads = new Thread[2];

        for (int i = 0; i < 2; i++) {

            threads[i] = new Thread(
                counters[i], counters[i].getName()
            );

            threads[i].start();
        }

        try {
            for (int i = 0; i < 2; i++) {
                threads[i].join();
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }

        System.out.println("\n---- Day summary ----");

        int totalRejected = 0;

        for (int i = 0; i < 2; i++) {

            System.out.println(
                counters[i].getName() + ": "
                + counters[i].getBills() + " bill(s), "
                + counters[i].getRejected() + " rejected, Rs. "
                + counters[i].getAmount()
            );

            totalRejected += counters[i].getRejected();
        }

        System.out.println("Total bills: " + sales.getBillCount());
        System.out.println("Rejected: " + totalRejected);
        System.out.println("Day total: Rs. " + sales.getTotal());
    }
}
