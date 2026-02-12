package org.example.factorypayment.enums;


public enum PaymentStatus {
    SUCCESS("SUCCESS"),
    FAILED("FAILED"),
    PROCESSING("PROCESSING");
    public String paymentStatus;
    PaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }
    public String getPaymentStatus(){
        return paymentStatus;
    }
}
