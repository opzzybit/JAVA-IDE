import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AccountTest {

    @Test
    public void testThatAccountStartsWithZeroBalance() {
        Account account = new Account(2000000001L, "Opzzy", 1234);
        assertEquals(0, account.getBalance(1234));
    }

    @Test
    public void testThat5kIsDeposited() {
        Account accountDeposit = new Account(2000000001L, "Opzzy", 1234);
        assertEquals(0, accountDeposit.getBalance(1234));

        accountDeposit.deposit(5_000, 1234);
        assertEquals(5_000, accountDeposit.getBalance(1234));
    }

    @Test
    public void testThat2kCanBeWithdrawn() {
        Account accountWithdraw = new Account(2000000001L, "Opeyemi", 2027);
        assertEquals(0, accountWithdraw.getBalance(2027));

        accountWithdraw.deposit(5_000, 2027);
        assertEquals(5_000, accountWithdraw.getBalance(2027));

        accountWithdraw.withdraw(2_000, 2027);
        assertEquals(3_000, accountWithdraw.getBalance(2027));
    }

    @Test
    public void testForInsufficientFunds() {
        Account accountWithdraw = new Account(2000000001L, "Precious", 2008);
        assertEquals(0, accountWithdraw.getBalance(2008));

        accountWithdraw.deposit(5_000, 2008);
        assertEquals(5_000, accountWithdraw.getBalance(2008));

        accountWithdraw.withdraw(9_000, 2008);
        assertEquals(5_000, accountWithdraw.getBalance(2008));
    }

    @Test
    public void testThatNegativeInputtedNumbers_DoesNotWork_ItReturnsTheBalance() {
        Account accountCheck = new Account(2000000001L, "Opzzy", 2000);
        assertEquals(0, accountCheck.getBalance(2000));

        accountCheck.deposit(5_000, 2000);
        assertEquals(5_000, accountCheck.getBalance(2000));

        accountCheck.deposit(-1_000, 2000);
        assertEquals(5_000, accountCheck.getBalance(2000));

        accountCheck.withdraw(-1_000, 2000);
        assertEquals(5_000, accountCheck.getBalance(2000));
    }

    @Test
    public void testThatTheTransactionPinIsVerifiedProperly() {
        Account accountCheck = new Account(2000000001L, "Precious", 2008);
        assertDoesNotThrow(() -> accountCheck.verifyPin(2008));
    }

    @Test
    public void testThatIfWrongPinIsEntered_AccountThrowsSecurityException() {
        Account accountCheck = new Account(2000000001L, "Precious", 2008);
        try {
            accountCheck.verifyPin(9999);
            fail("Expected SecurityException for invalid PIN");
        } catch (SecurityException error) {
            System.err.println(error.getMessage());
        }
    }

    @Test
    public void testThatIfNon4DigitPinIsUsed_AccountThrowsIllegalArgumentException() {
        try {
            new Account(2000000001L, "Opzzy", 123);
            fail("Expected IllegalArgumentException for non-4-digit PIN");
        } catch (IllegalArgumentException error) {
            System.err.println(error.getMessage());
        }
    }

    @Test
    public void testThatMultipleTransactionsCanBeMadeAtOnce() {
        Account accountCheck = new Account(2000000001L, "Opzzy", 1111);
        assertEquals(0, accountCheck.getBalance(1111));

        accountCheck.deposit(10_000, 1111);
        assertEquals(10_000, accountCheck.getBalance(1111));

        accountCheck.withdraw(2_000, 1111);
        assertEquals(8_000, accountCheck.getBalance(1111));

        accountCheck.deposit(1_000, 1111);
        assertEquals(9_000, accountCheck.getBalance(1111));

        accountCheck.deposit(-8_000, 1111);
        assertEquals(9_000, accountCheck.getBalance(1111));

        accountCheck.withdraw(4_800, 1111);
        assertEquals(4_200, accountCheck.getBalance(1111));
    }

    @Test
    public void testThatTransactionPin_CanBeChanged_AndOldPinThrowsException() {
        Account pinCheck = new Account(2000000001L, "Precious", 2008);
        pinCheck.changeTransactionPin(2008, 3478);

        assertEquals(0, pinCheck.getBalance(3478));

        try {
            pinCheck.getBalance(2008);
            fail("Expected SecurityException when using old PIN");
        } catch (SecurityException error) {
            System.err.println(error.getMessage());
        }
    }
}
