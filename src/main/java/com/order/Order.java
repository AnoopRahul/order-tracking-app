package com.order;

public class Order {

    private String status;

    public Order() {
        this.status = "CREATED";
    }

    public void process() {
        if (!status.equals("CREATED")) {
            throw new IllegalStateException("Invalid state transition");
        }
        status = "PROCESSED";
    }

    public void ship() {
        if (!status.equals("PROCESSED")) {
            throw new IllegalStateException("Invalid state transition");
        }
        status = "SHIPPED";
    }

    public void deliver() {
        if (!status.equals("SHIPPED")) {
            throw new IllegalStateException("Invalid state transition");
        }
        status = "DELIVERED";
    }

    public String getStatus() {
        return status;
    }
}