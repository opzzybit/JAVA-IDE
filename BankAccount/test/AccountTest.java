import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AccountTest {

    private Account account;

    @BeforeEach
    public void setUp() {
        account = new Account(2000000001L, "Opzzy", 1234);
    }

    @Test
    public void testThatAccountStartsWithZeroBalance() {
        assertEquals(0, account.getBalance(1234));
    }

    @Test
    public void testThat5kIsDeposited() {
        account.deposit(5_000, 1234);
        assertEquals(5_000, account.getBalance(1234));
    }

    @Test
    public void testThatIfNegativeOrZeroAmountIsDeposited_ItThrowsInvalidAmountException() {
        assertThrows(InvalidAmountException.class, () -> account.deposit(-1_000, 1234));
        assertThrows(InvalidAmountException.class, () -> account.deposit(0, 1234));
        assertEquals(0, account.getBalance(1234));
    }

    @Test
    public void testThat2kCanBeWithdrawn() {
        account.deposit(5_000, 1234);
        assertEquals(5_000, account.getBalance(1234));

        account.withdraw(2_000, 1234);
        assertEquals(3_000, account.getBalance(1234));
    }

    @Test
    public void testThatEntireBalanceCanBeWithdrawn() {
        account.deposit(5_000, 1234);
        account.withdraw(5_000, 1234);
        assertEquals(0, account.getBalance(1234));
    }

    @Test
    public void testThatIfNegativeOrZeroAmountIsWithdrawn_ItThrowsInvalidAmountException() {
        account.deposit(5_000, 1234);

        assertThrows(InvalidAmountException.class, () -> account.withdraw(-1_000, 1234));
        assertThrows(InvalidAmountException.class, () -> account.withdraw(0, 1234));
        assertEquals(5_000, account.getBalance(1234));
    }

    @Test
    public void testThatIfWithdrawalExceedsBalance_ItThrowsInsufficientFundsException() {
        account.deposit(5_000, 1234);

        assertThrows(InsufficientFundsException.class, () -> account.withdraw(9_000, 1234));
        assertEquals(5_000, account.getBalance(1234));
    }

    @Test
    public void testThatTheTransactionPinIsVerifiedProperly() {
        assertDoesNotThrow(() -> account.verifyPin(1234));
    }

    @Test
    public void testThatIfWrongPinIsEntered_ItThrowsInvalidPinException() {
        assertThrows(InvalidPinException.class, () -> account.verifyPin(9999));
    }

    @Test
    public void testThatIfNon4DigitPinIsUsed_ItThrowsInvalidPinException() {
        assertThrows(InvalidPinException.class, () -> new Account(2000000002L, "Opeyemi", 123));
        assertThrows(InvalidPinException.class, () -> new Account(2000000003L, "Precious", 12345));
        assertThrows(InvalidPinException.class, () -> new Account(2000000004L, "Precious", -1234));
    }

    @Test
    public void testThatMultipleTransactionsCanBeMadeAtOnce() {
        account.deposit(10_000, 1234);
        assertEquals(10_000, account.getBalance(1234));

        account.withdraw(2_000, 1234);
        assertEquals(8_000, account.getBalance(1234));

        account.deposit(1_000, 1234);
        assertEquals(9_000, account.getBalance(1234));

        account.withdraw(4_800, 1234);
        assertEquals(4_200, account.getBalance(1234));
    }

    @Test
    public void testThatTransactionPinCanBeChanged_AndOldPinThrowsInvalidPinException() {
        account.changeTransactionPin(1234, 3478);

        assertEquals(0, account.getBalance(3478));
        assertThrows(InvalidPinException.class, () -> account.getBalance(1234));
    }
}
