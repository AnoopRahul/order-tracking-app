package com.order;

public class Main {
    public static void main(String[] args) {
        System.out.println("Order Tracking App Running...");

        Order order = new Order();
        order.process();
        order.ship();
        order.deliver();

        System.out.println("Final Status: " + order.getStatus());

        // Keep app alive (VERY IMPORTANT for Kubernetes)
        while (true) {
            try {
                Thread.sleep(10000);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}