package main.java.com.example.parkinglot.payment;

import java.util.Date;

public abstract class Payment {

    private double amount;
    private Date paymentDate;

    public abstract boolean initiatePayment(double amount);

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public Date getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(Date paymentDate) {
        this.paymentDate = paymentDate;
    }

}
