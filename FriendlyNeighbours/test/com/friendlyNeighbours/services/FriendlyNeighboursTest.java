package com.friendlyNeighbours.services;

import com.friendlyNeighbours.data.models.*;
import com.friendlyNeighbours.exceptions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class FriendlyNeighboursTest {

    private GroupAdmin admin;
    private Neighbor neighborOne;
    private Neighbor neighborTwo;
    private Group group;

    @BeforeEach
    public void setUp() {
        admin = new GroupAdmin(1, 101, "Opzzy", "opzzy@gmail.com", "2008");
        neighborOne = new Neighbor(102, "Opeyemi", "opeyemi@gmail.com", "1234");
        neighborTwo = new Neighbor(103, "Precious", "precious@gmail.com", "5678");
        group = admin.createGroup(1, "Lekki Phase 1");
    }

    @Test
    public void testThatAdminNeighborsAndGroupExist() {
        assertNotNull(admin);
        assertNotNull(neighborOne);
        assertNotNull(neighborTwo);
        assertNotNull(group);
    }

    @Test
    public void testThatNeighborCanRegisterAndLogin() {
        neighborOne.register();
        assertTrue(neighborOne.isLoggedIn());

        assertThrows(InvalidCredentialsException.class, () ->
                neighborOne.login("opeyemi@gmail.com", "wrong"));
    }

    @Test
    public void testThatUnverifiedNeighborCannotCreateOrJoinGroup() {
        assertFalse(neighborOne.isVerified());
        assertThrows(UnverifiedNeighborException.class, () ->
                neighborOne.createGroup(2, "Yaba Estate"));

        assertThrows(UnverifiedNeighborException.class, () ->
                neighborOne.joinGroup(group));
    }

    @Test
    public void testThatAdminCanVerifyNeighborAndNeighborCanJoinGroup() {
        admin.verifyIdentity(neighborOne);
        assertTrue(neighborOne.isVerified());

        neighborOne.joinGroup(group);
        assertEquals(2, group.getMembers().size());
    }

    @Test
    public void testThatBillIsSplitEquallyAmongMembers() {
        admin.verifyIdentity(neighborOne);
        admin.verifyIdentity(neighborTwo);
        neighborOne.joinGroup(group);
        neighborTwo.joinGroup(group);

        SharedExpense expense = admin.createSharedExpense(1, group, "Generator Diesel", 30_000.0);
        assertEquals(3, expense.getBillSplits().size());
        assertEquals(10_000.0, expense.getBillSplits().get(0).getAmountOwed());
    }

    @Test
    public void testThatNeighborCanMakeAndConfirmPayment() {
        admin.verifyIdentity(neighborOne);
        neighborOne.joinGroup(group);

        SharedExpense expense = admin.createSharedExpense(1, group, "Security Levy", 20_000.0);

        assertThrows(InvalidAmountException.class, () ->
                neighborOne.makePayment(1, expense.getBillSplits().get(1), 5_000.0));

        Payment payment = neighborOne.makePayment(1, expense.getBillSplits().get(1), 10_000.0);
        assertFalse(payment.isConfirmed());

        neighborOne.confirmPayment(payment);
        assertTrue(payment.isConfirmed());
        assertTrue(expense.getBillSplits().get(1).isPaid());
        assertEquals(1, neighborOne.viewPaymentHistory().size());

        assertThrows(DuplicatePaymentException.class, () ->
                neighborOne.confirmPayment(payment));
    }

    @Test
    public void testThatAdminCanViewPendingBillsAndSendReminder() {
        admin.verifyIdentity(neighborOne);
        neighborOne.joinGroup(group);

        admin.createSharedExpense(1, group, "Waste Disposal", 10_000.0);
        assertEquals(2, admin.viewPendingBills(group).size());

        assertEquals("Opeyemi", admin.sendReminder(1, admin.viewPendingBills(group).get(1), "Please settle your waste disposal split.").getRecipient().getName());
        assertEquals(1, admin.getSentReminders().size());
    }

    @Test
    public void testThatAdminAndNeighborManageBillsDifferently() {
        assertEquals("com.friendlyNeighbours.data.models.GroupAdmin Opzzy managing and auditing group-wide bills.", admin.manageBills());
        assertEquals("com.friendlyNeighbours.data.models.Neighbor Opeyemi viewing personal bills.", neighborOne.manageBills());
    }
}
