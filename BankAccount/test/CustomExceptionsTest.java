import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CustomExceptionsTest {

    private InvalidAmountException invalidAmountException;
    private InsufficientFundsException insufficientFundsException;
    private InvalidPinException invalidPinException;
    private AccountNotFoundException accountNotFoundException;

    @BeforeEach
    public void setUp() {
        invalidAmountException = new InvalidAmountException("Amount must be greater than zero");
        insufficientFundsException = new InsufficientFundsException("Insufficient funds");
        invalidPinException = new InvalidPinException("Invalid PIN");
        accountNotFoundException = new AccountNotFoundException("Account number not found");
    }

    @Test
    public void testThatInvalidAmountExceptionExists() {
        assertNotNull(invalidAmountException);
    }

    @Test
    public void testThatInsufficientFundsExceptionExists() {
        assertNotNull(insufficientFundsException);
    }

    @Test
    public void testThatInvalidPinExceptionExists() {
        assertNotNull(invalidPinException);
    }

    @Test
    public void testThatAccountNotFoundExceptionExists() {
        assertNotNull(accountNotFoundException);
    }

    @Test
    public void testThatInvalidAmountExceptionStoresMessageAndExtendsRuntimeException() {
        assertEquals("Amount must be greater than zero", invalidAmountException.getMessage());
        assertTrue(invalidAmountException instanceof RuntimeException);
    }

    @Test
    public void testThatInvalidAmountExceptionCanBeThrown() {
        InvalidAmountException thrown = assertThrows(InvalidAmountException.class, () -> {
            throw invalidAmountException;
        });
        assertEquals("Amount must be greater than zero", thrown.getMessage());
    }

    @Test
    public void testThatInsufficientFundsExceptionStoresMessageAndExtendsRuntimeException() {
        assertEquals("Insufficient funds", insufficientFundsException.getMessage());
        assertTrue(insufficientFundsException instanceof RuntimeException);
    }

    @Test
    public void testThatInsufficientFundsExceptionCanBeThrown() {
        InsufficientFundsException thrown = assertThrows(InsufficientFundsException.class, () -> {
            throw insufficientFundsException;
        });
        assertEquals("Insufficient funds", thrown.getMessage());
    }

    @Test
    public void testThatInvalidPinExceptionStoresMessageAndExtendsRuntimeException() {
        assertEquals("Invalid PIN", invalidPinException.getMessage());
        assertTrue(invalidPinException instanceof RuntimeException);
    }

    @Test
    public void testThatInvalidPinExceptionCanBeThrown() {
        InvalidPinException thrown = assertThrows(InvalidPinException.class, () -> {
            throw invalidPinException;
        });
        assertEquals("Invalid PIN", thrown.getMessage());
    }

    @Test
    public void testThatAccountNotFoundExceptionStoresMessageAndExtendsRuntimeException() {
        assertEquals("Account number not found", accountNotFoundException.getMessage());
        assertTrue(accountNotFoundException instanceof RuntimeException);
    }

    @Test
    public void testThatAccountNotFoundExceptionCanBeThrown() {
        AccountNotFoundException thrown = assertThrows(AccountNotFoundException.class, () -> {
            throw accountNotFoundException;
        });
        assertEquals("Account number not found", thrown.getMessage());
    }
}
