package com.example.payment_management.dto;

public class RefundRequestDTO {
    private int paymentId;
    
    // getters & setters
	public int getPaymentId() {
		return paymentId;
	}

	public void setPaymentId(int paymentId) {
		this.paymentId = paymentId;
	}

	@Override
	public String toString() {
		return "RefundRequestDTO [paymentId=" + paymentId + "]";
	}


    
}
