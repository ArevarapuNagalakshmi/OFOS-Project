package com.Payments.Payment.DTO;

import java.util.Objects;

public class PaymentDto {
    private Long id;
    private String holderName;
    private String totalAmount;
    public PaymentDto(Long id, String holderName, String totalAmount) {
        this.id = id;
        this.holderName = holderName;
        this.totalAmount = totalAmount;
    }

    public PaymentDto() {
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        PaymentDto that = (PaymentDto) o;
        return Objects.equals(id, that.id) && Objects.equals(holderName, that.holderName) && Objects.equals(totalAmount, that.totalAmount);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, holderName, totalAmount);
    }

    @Override
    public String toString() {
        return "PaymentDto{" +
                "id=" + id +
                ", holderName='" + holderName + '\'' +
                ", totalAmount='" + totalAmount + '\'' +
                '}';
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getHolderName() {
        return holderName;
    }

    public void setHolderName(String holderName) {
        this.holderName = holderName;
    }

    public String getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(String totalAmount) {
        this.totalAmount = totalAmount;
    }
}
