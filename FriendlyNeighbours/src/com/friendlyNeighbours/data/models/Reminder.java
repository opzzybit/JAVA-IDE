package com.friendlyNeighbours.data.models;

import com.friendlyNeighbours.exceptions.*;
import java.time.LocalDate;

public class Reminder {
    private int reminderId;
    private Neighbor recipient;
    private String message;
    private LocalDate sentDate;

    public Reminder(int reminderId, Neighbor recipient, String message) {
        if (recipient == null) {
            throw new InvalidInputException("com.friendlyNeighbours.data.models.Reminder recipient cannot be null.");
        }
        if (message == null || message.trim().isEmpty()) {
            throw new InvalidInputException("com.friendlyNeighbours.data.models.Reminder message cannot be empty.");
        }
        this.reminderId = reminderId;
        this.recipient = recipient;
        this.message = message;
        this.sentDate = LocalDate.now();
    }

    public int getReminderId() {
        return reminderId;
    }

    public Neighbor getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    public LocalDate getSentDate() {
        return sentDate;
    }
}
