package com.pancakeshop.order;

import com.pancakeshop.payment.Payable;
import com.pancakeshop.product.PancakeComponent;
import com.pancakeshop.util.Money;

public class Order {

    private String orderId;
    private String customerName;
    private PancakeComponent item;
    private OrderStatus status = OrderStatus.NEW;

    public Order(String orderId, String customerName, PancakeComponent item) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.item = item;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public PancakeComponent getItem() {
        return item;
    }

    public void setItem(PancakeComponent item) {
        this.item = item;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public boolean isOpen() {
        return status == OrderStatus.NEW;
    }

    public double getTotal() {
        return Money.round(item.getPrice());
    }

    public boolean pay(Payable method) {
        if (!isOpen()) {
            System.out.println("This order is already " + status + ".");
            return false;
        }
        boolean accepted = method.processPayment(getTotal());
        if (accepted) {
            status = OrderStatus.PAID;
        }
        return accepted;
    }

    public void cancel() {
        if (isOpen()) {
            status = OrderStatus.CANCELLED;
        } else {
            System.out.println("This order is already " + status + ".");
        }
    }

    public void printSummary() {
        System.out.println();
        System.out.println("Order " + orderId + " for " + customerName);
        System.out.println("  " + item.getDescription());
        System.out.println("  Total: " + Money.format(getTotal()));
        System.out.println("  Status: " + status);
    }
}
