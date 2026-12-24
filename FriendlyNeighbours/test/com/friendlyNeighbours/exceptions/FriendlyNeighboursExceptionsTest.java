package com.friendlyNeighbours.exceptions;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class FriendlyNeighboursExceptionsTest {

    private InvalidInputException invalidInputException;
    private InvalidCredentialsException invalidCredentialsException;
    private UnverifiedNeighborException unverifiedNeighborException;
    private InvalidAmountException invalidAmountException;
    private ResourceNotFoundException resourceNotFoundException;
    private DuplicatePaymentException duplicatePaymentException;

    @BeforeEach
    public void setUp() {
        invalidInputException = new InvalidInputException("Invalid input provided.");
        invalidCredentialsException = new InvalidCredentialsException("Invalid email or password.");
        unverifiedNeighborException = new UnverifiedNeighborException("com.friendlyNeighbours.data.models.Neighbor identity is not verified.");
        invalidAmountException = new InvalidAmountException("Amount must be greater than zero.");
        resourceNotFoundException = new ResourceNotFoundException("Resource not found.");
        duplicatePaymentException = new DuplicatePaymentException("com.friendlyNeighbours.data.models.Payment has already been made.");
    }

    @Test
    public void testThatInvalidInputExceptionExists() {
        assertNotNull(invalidInputException);
    }

    @Test
    public void testThatInvalidCredentialsExceptionExists() {
        assertNotNull(invalidCredentialsException);
    }

    @Test
    public void testThatUnverifiedNeighborExceptionExists() {
        assertNotNull(unverifiedNeighborException);
    }

    @Test
    public void testThatInvalidAmountExceptionExists() {
        assertNotNull(invalidAmountException);
    }

    @Test
    public void testThatResourceNotFoundExceptionExists() {
        assertNotNull(resourceNotFoundException);
    }

    @Test
    public void testThatDuplicatePaymentExceptionExists() {
        assertNotNull(duplicatePaymentException);
    }

    @Test
    public void testThatInvalidInputExceptionStoresMessageAndCanBeThrown() {
        assertTrue(invalidInputException instanceof RuntimeException);
        InvalidInputException thrown = assertThrows(InvalidInputException.class, () -> {
            throw invalidInputException;
        });
        assertEquals("Invalid input provided.", thrown.getMessage());
    }

    @Test
    public void testThatInvalidCredentialsExceptionStoresMessageAndCanBeThrown() {
        assertTrue(invalidCredentialsException instanceof RuntimeException);
        InvalidCredentialsException thrown = assertThrows(InvalidCredentialsException.class, () -> {
            throw invalidCredentialsException;
        });
        assertEquals("Invalid email or password.", thrown.getMessage());
    }

    @Test
    public void testThatUnverifiedNeighborExceptionStoresMessageAndCanBeThrown() {
        assertTrue(unverifiedNeighborException instanceof RuntimeException);
        UnverifiedNeighborException thrown = assertThrows(UnverifiedNeighborException.class, () -> {
            throw unverifiedNeighborException;
        });
        assertEquals("com.friendlyNeighbours.data.models.Neighbor identity is not verified.", thrown.getMessage());
    }

    @Test
    public void testThatInvalidAmountExceptionStoresMessageAndCanBeThrown() {
        assertTrue(invalidAmountException instanceof RuntimeException);
        InvalidAmountException thrown = assertThrows(InvalidAmountException.class, () -> {
            throw invalidAmountException;
        });
        assertEquals("Amount must be greater than zero.", thrown.getMessage());
    }

    @Test
    public void testThatResourceNotFoundExceptionStoresMessageAndCanBeThrown() {
        assertTrue(resourceNotFoundException instanceof RuntimeException);
        ResourceNotFoundException thrown = assertThrows(ResourceNotFoundException.class, () -> {
            throw resourceNotFoundException;
        });
        assertEquals("Resource not found.", thrown.getMessage());
    }

    @Test
    public void testThatDuplicatePaymentExceptionStoresMessageAndCanBeThrown() {
        assertTrue(duplicatePaymentException instanceof RuntimeException);
        DuplicatePaymentException thrown = assertThrows(DuplicatePaymentException.class, () -> {
            throw duplicatePaymentException;
        });
        assertEquals("com.friendlyNeighbours.data.models.Payment has already been made.", thrown.getMessage());
    }
}
