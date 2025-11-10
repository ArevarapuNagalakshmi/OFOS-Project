package com.Orders.Order.Dto;

import java.util.Objects;

public class OrderDto {
    private Long orderId;
    private Double totalAmount;
    private String orderStatus;
    private String paymentStatus;
    private String deliveryAddress;
    private String menuCode;

    public OrderDto(Long orderId, Double totalAmount, String orderStatus, String paymentStatus, String deliveryAddress, String menuCode) {
        this.orderId = orderId;
        this.totalAmount = totalAmount;
        this.orderStatus = orderStatus;
        this.paymentStatus = paymentStatus;
        this.deliveryAddress = deliveryAddress;
        this.menuCode = menuCode;
    }

    public OrderDto() {
        super();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        OrderDto orderDto = (OrderDto) o;
        return Objects.equals(orderId, orderDto.orderId) && Objects.equals(totalAmount, orderDto.totalAmount) && Objects.equals(orderStatus, orderDto.orderStatus) && Objects.equals(paymentStatus, orderDto.paymentStatus) && Objects.equals(deliveryAddress, orderDto.deliveryAddress) && Objects.equals(menuCode, orderDto.menuCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(orderId, totalAmount, orderStatus, paymentStatus, deliveryAddress, menuCode);
    }

    @Override
    public String toString() {
        return "OrderDto{" +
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
