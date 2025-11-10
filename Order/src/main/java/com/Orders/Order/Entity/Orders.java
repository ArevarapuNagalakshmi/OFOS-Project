package com.Orders.Order.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.util.Objects;

@Entity
public class Orders {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderId;
    private Double totalAmount;
    private String orderStatus;
    private String paymentStatus;
    private String deliveryAddress;
    private String menuCode;

    public Orders(Long orderId, Double totalAmount, String orderStatus, String paymentStatus, String deliveryAddress, String menuCode) {
        this.orderId = orderId;
        this.totalAmount = totalAmount;
        this.orderStatus = orderStatus;
        this.paymentStatus = paymentStatus;
        this.deliveryAddress = deliveryAddress;
        this.menuCode = menuCode;
    }

    public Orders() {
        super();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Orders orders = (Orders) o;
        return Objects.equals(orderId, orders.orderId) && Objects.equals(totalAmount, orders.totalAmount) && Objects.equals(orderStatus, orders.orderStatus) && Objects.equals(paymentStatus, orders.paymentStatus) && Objects.equals(deliveryAddress, orders.deliveryAddress) && Objects.equals(menuCode, orders.menuCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(orderId, totalAmount, orderStatus, paymentStatus, deliveryAddress, menuCode);
    }

    @Override
    public String toString() {
        return "Orders{" +
                "orderId=" + orderId +
                ", totalAmount=" + totalAmount +
                ", orderStatus='" + orderStatus + '\'' +
                ", paymentStatus='" + paymentStatus + '\'' +
                ", deliveryAddress='" + deliveryAddress + '\'' +
                ", menuCode='" + menuCode + '\'' +
                '}';
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    public String getMenuCode() {
        return menuCode;
    }

    public void setMenuCode(String menuCode) {
        this.menuCode = menuCode;
    }
}


