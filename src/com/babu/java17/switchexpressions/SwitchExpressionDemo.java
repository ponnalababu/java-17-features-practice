package com.babu.java17.switchexpressions;

enum OrderStatus {
    NEW, PROCESSING, SHIPPED, DELIVERED, CANCELLED
}

record Order(int id, OrderStatus status, double amount) {}

public class SwitchExpressionDemo {

    public static void main(String[] args) {
        Order order1 = new Order(501, OrderStatus.SHIPPED, 1500.00);
        Order order2 = new Order(502, OrderStatus.CANCELLED, 800.00);

        System.out.println("Order " + order1.id() + ": " + getStatusMessage(order1));
        System.out.println("Order " + order2.id() + ": " + getStatusMessage(order2));
    }

    static String getStatusMessage(Order order) {
        // Switch expression returns a value directly (no fall-through, no 'break' needed)
        return switch (order.status()) {
            case NEW, PROCESSING -> "Order is being prepared in the warehouse.";
            case SHIPPED -> "Order is on the way!";
            case DELIVERED -> "Order delivered. Enjoy!";
            case CANCELLED -> {
                // Multi-line block inside a switch expression uses 'yield' to return a value
                double refund = order.amount();
                yield "Order cancelled. Refund of Rs. " + refund + " initiated.";
            }
        };
    }
}
