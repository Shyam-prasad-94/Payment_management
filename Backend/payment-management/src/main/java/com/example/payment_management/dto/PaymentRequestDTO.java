package com.example.payment_management.dto;

public class PaymentRequestDTO {
    private int orderId;
    private double amount;
    private String paymentMethod;
    
    // getters & setters
	public int getOrderId() {
		return orderId;
	}
	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	public String getPaymentMethod() {
		return paymentMethod;
	}
	public void setPaymentMethod(String paymentMethod) {
		this.paymentMethod = paymentMethod;
	}
	@Override
	public String toString() {
		return "PaymentRequestDTO [orderId=" + orderId + ", amount=" + amount + ", paymentMethod=" + paymentMethod
				+ "]";
	}

   
    
    
}

