package com.friendlyNeighbours.data.models;

import com.friendlyNeighbours.exceptions.*;

import java.util.ArrayList;
import java.util.List;

public class Group {
    private int groupId;
    private String groupName;
    private List<Neighbor> members;
    private List<SharedExpense> expenses;

    public Group(int groupId, String groupName) {
        if (groupName == null || groupName.trim().isEmpty()) {
            throw new InvalidInputException("Group name cannot be empty.");
        }
        this.groupId = groupId;
        this.groupName = groupName;
        this.members = new ArrayList<>();
        this.expenses = new ArrayList<>();
    }

    public int getGroupId() {
        return groupId;
    }

    public String getGroupName() {
        return groupName;
    }

    public List<Neighbor> getMembers() {
        return members;
    }

    public List<SharedExpense> getExpenses() {
        return expenses;
    }

    public void addMember(Neighbor neighbor) {
        if (neighbor == null) {
            throw new InvalidInputException("Neighbor cannot be null.");
        }
        if (!neighbor.isVerified()) {
            throw new UnverifiedNeighborException("Neighbor identity must be verified before joining a group.");
        }
        if (members.contains(neighbor)) {
            throw new InvalidInputException("Neighbor is already a member of this group.");
        }
        members.add(neighbor);
    }

    public void addExpense(SharedExpense expense) {
        if (expense == null) {
            throw new InvalidInputException("Expense cannot be null.");
        }
        expenses.add(expense);
    }
}
