package com.friendlyNeighbours.data.models;

import com.friendlyNeighbours.exceptions.*;

import java.util.ArrayList;
import java.util.List;

public class Neighbor {
    private int neighborId;
    private String name;
    private String email;
    private String password;
    private boolean isVerified;
    private boolean isLoggedIn;
    private List<Payment> paymentHistory;

    public Neighbor(int neighborId, String name, String email, String password) {
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidInputException("Name cannot be empty.");
        }
        if (email == null || !email.contains("@")) {
            throw new InvalidInputException("A valid email is required.");
        }
        if (password == null || password.length() < 4) {
            throw new InvalidInputException("Password must be at least 4 characters.");
        }
        this.neighborId = neighborId;
        this.name = name;
        this.email = email;
        this.password = password;
        this.isVerified = false;
        this.isLoggedIn = false;
        this.paymentHistory = new ArrayList<>();
    }

    public int getNeighborId() {
        return neighborId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public boolean isVerified() {
        return isVerified;
    }

    public void setVerified(boolean verified) {
        this.isVerified = verified;
    }

    public boolean isLoggedIn() {
        return isLoggedIn;
    }

    public void register() {
        this.isLoggedIn = true;
    }

    public void login(String email, String password) {
        if (!this.email.equalsIgnoreCase(email) || !this.password.equals(password)) {
            throw new InvalidCredentialsException("Invalid email or password.");
        }
        this.isLoggedIn = true;
    }

    public Group createGroup(int groupId, String groupName) {
        if (!isVerified) {
            throw new UnverifiedNeighborException("Only verified neighbors can create a group.");
        }
        Group group = new Group(groupId, groupName);
        group.addMember(this);
        return group;
    }

    public void joinGroup(Group group) {
        if (group == null) {
            throw new ResourceNotFoundException("com.friendlyNeighbours.data.models.Group not found.");
        }
        group.addMember(this);
    }

    public SharedExpense createSharedExpense(int expenseId, Group group, String title, double totalAmount) {
        if (!isVerified) {
            throw new UnverifiedNeighborException("Only verified neighbors can create shared expenses.");
        }
        if (group == null || !group.getMembers().contains(this)) {
            throw new InvalidInputException("You must belong to the group to create an expense.");
        }
        SharedExpense expense = new SharedExpense(expenseId, title, totalAmount, this);
        expense.splitBill(group.getMembers());
        group.addExpense(expense);
        return expense;
    }

    public Payment makePayment(int paymentId, BillSplit billSplit, double amount) {
        if (billSplit == null) {
            throw new ResourceNotFoundException("Bill split not found.");
        }
        if (billSplit.getNeighbor() != this) {
            throw new InvalidInputException("This bill split does not belong to you.");
        }
        Payment payment = new Payment(paymentId, this, billSplit, amount);
        paymentHistory.add(payment);
        return payment;
    }

    public void confirmPayment(Payment payment) {
        if (payment == null) {
            throw new ResourceNotFoundException("com.friendlyNeighbours.data.models.Payment not found.");
        }
        payment.confirm();
    }

    public List<Payment> viewPaymentHistory() {
        return paymentHistory;
    }

    public String manageBills() {
        return "com.friendlyNeighbours.data.models.Neighbor " + name + " viewing personal bills.";
    }
}
