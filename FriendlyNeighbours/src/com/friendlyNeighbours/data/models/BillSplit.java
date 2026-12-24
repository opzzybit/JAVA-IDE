package com.friendlyNeighbours.data.models;
import com.friendlyNeighbours.exceptions.*;

public class BillSplit {
    private int splitId;
    private Neighbor neighbor;
    private double amountOwed;
    private boolean isPaid;

    public BillSplit(int splitId, Neighbor neighbor, double amountOwed) {
        if (neighbor == null) {
            throw new InvalidInputException("com.friendlyNeighbours.data.models.Neighbor cannot be null.");
        }
        if (amountOwed <= 0) {
            throw new InvalidAmountException("Amount owed must be greater than zero.");
        }
        this.splitId = splitId;
        this.neighbor = neighbor;
        this.amountOwed = amountOwed;
        this.isPaid = false;
    }

    public int getSplitId() {
        return splitId;
    }

    public Neighbor getNeighbor() {
        return neighbor;
    }

    public double getAmountOwed() {
        return amountOwed;
    }

    public boolean isPaid() {
        return isPaid;
    }

    public void markAsPaid() {
        if (this.isPaid) {
            throw new DuplicatePaymentException("This bill split has already been paid.");
        }
        this.isPaid = true;
    }
}
