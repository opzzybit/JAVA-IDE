package com.friendlyNeighbours.data.models;
import com.friendlyNeighbours.exceptions.*;

import java.util.ArrayList;
import java.util.List;

public class GroupAdmin extends Neighbor {
    private int adminId;
    private List<Reminder> sentReminders;

    public GroupAdmin(int adminId, int neighborId, String name, String email, String password) {
        super(neighborId, name, email, password);
        this.adminId = adminId;
        this.setVerified(true);
        this.sentReminders = new ArrayList<>();
    }

    public int getAdminId() {
        return adminId;
    }

    public List<Reminder> getSentReminders() {
        return sentReminders;
    }

    public void verifyIdentity(Neighbor neighbor) {
        if (neighbor == null) {
            throw new ResourceNotFoundException("com.friendlyNeighbours.data.models.Neighbor not found.");
        }
        neighbor.setVerified(true);
    }

    public List<BillSplit> viewPendingBills(Group group) {
        if (group == null) {
            throw new ResourceNotFoundException("com.friendlyNeighbours.data.models.Group not found.");
        }
        List<BillSplit> pendingBills = new ArrayList<>();
        for (SharedExpense expense : group.getExpenses()) {
            for (BillSplit split : expense.getBillSplits()) {
                if (!split.isPaid()) {
                    pendingBills.add(split);
                }
            }
        }
        return pendingBills;
    }

    public Reminder sendReminder(int reminderId, BillSplit pendingSplit, String message) {
        if (pendingSplit == null) {
            throw new ResourceNotFoundException("Bill split not found.");
        }
        if (pendingSplit.isPaid()) {
            throw new DuplicatePaymentException("Cannot send reminder: this bill is already paid.");
        }
        Reminder reminder = new Reminder(reminderId, pendingSplit.getNeighbor(), message);
        sentReminders.add(reminder);
        return reminder;
    }

    @Override
    public String manageBills() {
        return "com.friendlyNeighbours.data.models.GroupAdmin " + getName() + " managing and auditing group-wide bills.";
    }
}
