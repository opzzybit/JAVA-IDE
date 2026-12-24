package com.friendlyNeighbours.data.models;

import com.friendlyNeighbours.exceptions.*;
import java.time.LocalDate;

public class Payment {
    private int paymentId;
    private Neighbor payer;
    private BillSplit billSplit;
    private double amount;
    private LocalDate paymentDate;
    private boolean isConfirmed;

    public Payment(int paymentId, Neighbor payer, BillSplit billSplit, double amount) {
        if (payer == null || billSplit == null) {
            throw new InvalidInputException("Payer and bill split are required.");
        }
        if (amount <= 0) {
            throw new InvalidAmountException("com.friendlyNeighbours.data.models.Payment amount must be greater than zero.");
        }
        if (amount < billSplit.getAmountOwed()) {
            throw new InvalidAmountException("com.friendlyNeighbours.data.models.Payment amount is less than the amount owed.");
        }
        if (billSplit.isPaid()) {
            throw new DuplicatePaymentException("Bill split is already settled.");
        }
        this.paymentId = paymentId;
        this.payer = payer;
        this.billSplit = billSplit;
        this.amount = amount;
        this.paymentDate = LocalDate.now();
        this.isConfirmed = false;
    }

    public int getPaymentId() {
        return paymentId;
    }

    public Neighbor getPayer() {
        return payer;
    }

    public BillSplit getBillSplit() {
        return billSplit;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public boolean isConfirmed() {
        return isConfirmed;
    }

    public void confirm() {
        if (this.isConfirmed) {
            throw new DuplicatePaymentException("com.friendlyNeighbours.data.models.Payment has already been confirmed.");
        }
        this.isConfirmed = true;
        this.billSplit.markAsPaid();
    }
}
