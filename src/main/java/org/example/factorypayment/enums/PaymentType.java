package org.example.factorypayment.enums;

public enum PaymentType {
    UPI("UPI"),
    CARD("CARD"),
    NET_BANKING("NET_BANKING");
    public String paymentType;
    PaymentType(String paymentType) {
        this.paymentType = paymentType;
    }
    public String getPaymentType(){
        return paymentType;
    }
}
