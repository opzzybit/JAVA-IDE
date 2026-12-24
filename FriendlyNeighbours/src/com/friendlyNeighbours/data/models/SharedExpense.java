package com.friendlyNeighbours.data.models;

import com.friendlyNeighbours.exceptions.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class SharedExpense {
    private int expenseId;
    private String title;
    private double totalAmount;
    private LocalDate date;
    private Neighbor createdBy;
    private List<BillSplit> billSplits;

    public SharedExpense(int expenseId, String title, double totalAmount, Neighbor createdBy) {
        if (title == null || title.trim().isEmpty()) {
            throw new InvalidInputException("Expense title cannot be empty.");
        }
        if (totalAmount <= 0) {
            throw new InvalidAmountException("Total amount must be greater than zero.");
        }
        if (createdBy == null) {
            throw new InvalidInputException("Creator neighbor cannot be null.");
        }
        this.expenseId = expenseId;
        this.title = title;
        this.totalAmount = totalAmount;
        this.date = LocalDate.now();
        this.createdBy = createdBy;
        this.billSplits = new ArrayList<>();
    }

    public int getExpenseId() {
        return expenseId;
    }

    public String getTitle() {
        return title;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public LocalDate getDate() {
        return date;
    }

    public Neighbor getCreatedBy() {
        return createdBy;
    }

    public List<BillSplit> getBillSplits() {
        return billSplits;
    }

    public void splitBill(List<Neighbor> members) {
        if (members == null || members.isEmpty()) {
            throw new InvalidInputException("com.friendlyNeighbours.data.models.Group must have at least one member to split a bill.");
        }
        billSplits.clear();
        double share = totalAmount / members.size();
        int splitCounter = 1;
        for (Neighbor member : members) {
            billSplits.add(new BillSplit(splitCounter++, member, share));
        }
    }
}
