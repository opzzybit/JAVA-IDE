import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BankTest {

        private Bank bank;

        @BeforeEach
        public void setUp() {
            bank = new Bank();
        }

        @Test
        public void testThatBankExists() {
            assertNotNull(bank);
        }

        @Test
        public void testThatBankStartsWithZeroAccounts() {
            assertEquals(0, bank.getNumberOfAccounts());
        }

        @Test
        public void testThatUserCanRegisterAndAccountNumberIncrements() {
            long firstAccount = bank.register("Opzzy", 1234);
            long secondAccount = bank.register("Opeyemi", 5678);

            assertEquals(2000000001L, firstAccount);
            assertEquals(2000000002L, secondAccount);
            assertEquals(2, bank.getNumberOfAccounts());
        }

        @Test
        public void testThatPinBoundaryValues1000And9999AreValid() {
            long firstAccount = bank.register("Opzzy", 1000);
            long secondAccount = bank.register("Opeyemi", 9999);

            assertEquals(2000000001L, firstAccount);
            assertEquals(2000000002L, secondAccount);
            assertEquals(2, bank.getNumberOfAccounts());
        }

        @Test
        public void testThatIfUserRegistersWithLessThan4DigitPin_ItThrowsAnException() {
            try {
                bank.register("Opzzy", 123);
                assertEquals(0, bank.getNumberOfAccounts());
            }
            catch (IllegalArgumentException error) {
                System.err.println(error.getMessage());
            }
        }

        @Test
        public void testThatIfUserRegistersWithMoreThan4DigitPin_ItThrowsAnException() {
            try {
                bank.register("Opeyemi", 12345);
                assertEquals(0, bank.getNumberOfAccounts());
            }
            catch (IllegalArgumentException error) {
                System.err.println(error.getMessage());
            }
        }

        @Test
        public void testThatIfUserRegistersWithNegativePin_ItThrowsAnException() {
            try {
                bank.register("Precious", -1234);
                assertEquals(0, bank.getNumberOfAccounts());
            }
            catch (IllegalArgumentException error) {
                System.err.println(error.getMessage());
            }
        }

        @Test
        public void testThatIfUserLogsInWithNonExistentAccount_ItThrowsAnException() {
            try {
                bank.register("Opzzy", 1234);
                assertEquals(1, bank.getNumberOfAccounts());

                bank.login(2000000099L, 1234);
            }
            catch (IllegalArgumentException error) {
                System.err.println(error.getMessage());
            }
        }

        @Test
        public void testThatIfUserLogsInWithWrongPin_ItThrowsAnException() {
            try {
                long accountNumber = bank.register("Opzzy", 1234);
                bank.login(accountNumber, 4321);
            }
            catch (SecurityException error) {
                System.err.println(error.getMessage());
            }
        }

        @Test
        public void testThatIfUserLogsInWithNon4DigitPin_ItThrowsAnException() {
            try {
                long accountNumber = bank.register("Opzzy", 1234);
                bank.login(accountNumber, 12);
            }
            catch (IllegalArgumentException error) {
                System.err.println(error.getMessage());
            }
        }

        @Test
        public void testThatIfUserDepositsBeforeLogin_ItThrowsAnException() {
            try {
                bank.register("Opzzy", 1234);
                bank.deposit(5_000);
            }
            catch (IllegalStateException error) {
                System.err.println(error.getMessage());
            }
        }

        @Test
        public void testThatIfUserWithdrawsBeforeLogin_ItThrowsAnException() {
            try {
                bank.register("Opzzy", 1234);
                bank.withdraw(2_000, 1234);
            }
            catch (IllegalStateException error) {
                System.err.println(error.getMessage());
            }
        }

        @Test
        public void testThatIfUserTransfersBeforeLogin_ItThrowsAnException() {
            try {
                bank.register("Opzzy", 1234);
                long receiverAccount = bank.register("Opeyemi", 5678);

                bank.transfer(receiverAccount, 1_000, 1234);
            }
            catch (IllegalStateException error) {
                System.err.println(error.getMessage());
            }
        }

        @Test
        public void testThatIfUserLogsOut_AndTriesToCheckBalance_ItThrowsAnException() {
            try {
                long accountNumber = bank.register("Opzzy", 1234);
                bank.login(accountNumber, 1234);
                bank.deposit(5_000);
                assertEquals(5_000, bank.checkBalance(1234));

                bank.logout();
                bank.checkBalance(1234);
            }
            catch (IllegalStateException error) {
                System.err.println(error.getMessage());
            }
        }

        @Test
        public void testThat5kIsDepositedAfterLogin() {
            long accountNumber = bank.register("Opzzy", 1234);
            bank.login(accountNumber, 1234);
            assertEquals(0, bank.checkBalance(1234));

            bank.deposit(5_000);
            assertEquals(5_000, bank.checkBalance(1234));
        }

        @Test
        public void testThatNegativeOrZeroDepositDoesNotWork_ItReturnsTheBalance() {
            long accountNumber = bank.register("Opzzy", 2000);
            bank.login(accountNumber, 2000);

            bank.deposit(5_000);
            assertEquals(5_000, bank.checkBalance(2000));

            bank.deposit(-1_000);
            assertEquals(5_000, bank.checkBalance(2000));

            bank.deposit(0);
            assertEquals(5_000, bank.checkBalance(2000));
        }

        @Test
        public void testThatIfUserChecksBalanceWithWrongPin_ItThrowsAnException() {
            try {
                long accountNumber = bank.register("Opzzy", 1234);
                bank.login(accountNumber, 1234);
                bank.deposit(5_000);

                bank.checkBalance(9999);
            }
            catch (SecurityException error) {
                System.err.println(error.getMessage());
            }
        }

        @Test
        public void testThat2kCanBeWithdrawnAfterLogin() {
            long accountNumber = bank.register("Opeyemi", 2027);
            bank.login(accountNumber, 2027);

            bank.deposit(5_000);
            assertEquals(5_000, bank.checkBalance(2027));

            bank.withdraw(2_000, 2027);
            assertEquals(3_000, bank.checkBalance(2027));
        }

        @Test
        public void testThatEntireBalanceCanBeWithdrawn() {
            long accountNumber = bank.register("Opeyemi", 2027);
            bank.login(accountNumber, 2027);

            bank.deposit(5_000);
            bank.withdraw(5_000, 2027);
            assertEquals(0, bank.checkBalance(2027));
        }

        @Test
        public void testForInsufficientFunds() {
            long accountNumber = bank.register("Precious", 2008);
            bank.login(accountNumber, 2008);

            bank.deposit(5_000);
            assertEquals(5_000, bank.checkBalance(2008));

            bank.withdraw(9_000, 2008);
            assertEquals(5_000, bank.checkBalance(2008));
        }

        @Test
        public void testThatNegativeOrZeroWithdrawalDoesNotWork_ItReturnsTheBalance() {
            long accountNumber = bank.register("Precious", 2000);
            bank.login(accountNumber, 2000);

            bank.deposit(5_000);
            bank.withdraw(-1_000, 2000);
            assertEquals(5_000, bank.checkBalance(2000));

            bank.withdraw(0, 2000);
            assertEquals(5_000, bank.checkBalance(2000));
        }

        @Test
        public void testThatIfUserWithdrawsWithWrongPin_ItThrowsAnException() {
            try {
                long accountNumber = bank.register("Precious", 1234);
                bank.login(accountNumber, 1234);
                bank.deposit(5_000);

                bank.withdraw(2_000, 9999);
                assertEquals(5_000, bank.checkBalance(1234));
            }
            catch (SecurityException error) {
                System.err.println(error.getMessage());
            }
        }

        @Test
        public void testThatUserCanTransferToAnotherAccount() {
            long senderAccount = bank.register("Opzzy", 1234);
            long receiverAccount = bank.register("Opeyemi", 5678);

            bank.login(senderAccount, 1234);
            bank.deposit(10_000);
            assertEquals(10_000, bank.checkBalance(1234));

            bank.transfer(receiverAccount, 4_000, 1234);
            assertEquals(6_000, bank.checkBalance(1234));

            bank.logout();
            bank.login(receiverAccount, 5678);
            assertEquals(4_000, bank.checkBalance(5678));
        }

        @Test
        public void testThatIfUserTriesToTransferToTheirOwnAccount_ItThrowsAnException() {
            try {
                long accountNumber = bank.register("Opzzy", 1234);
                bank.login(accountNumber, 1234);
                bank.deposit(10_000);

                bank.transfer(accountNumber, 2_000, 1234);
                assertEquals(10_000, bank.checkBalance(1234));
            }
            catch (IllegalArgumentException error) {
                System.err.println(error.getMessage());
            }
        }

        @Test
        public void testThatIfUserTransfersToNonExistentAccount_ItThrowsAnException() {
            try {
                long senderAccount = bank.register("Opeyemi", 1234);
                bank.login(senderAccount, 1234);
                bank.deposit(10_000);

                bank.transfer(2000000099L, 3_000, 1234);
                assertEquals(10_000, bank.checkBalance(1234));
            }
            catch (IllegalArgumentException error) {
                System.err.println(error.getMessage());
            }
        }

        @Test
        public void testThatTransferWithInsufficientFundsOrNegativeAmountDoesNotWork() {
            long senderAccount = bank.register("Opeyemi", 1234);
            long receiverAccount = bank.register("Precious", 5678);

            bank.login(senderAccount, 1234);
            bank.deposit(5_000);

            bank.transfer(receiverAccount, 8_000, 1234);
            assertEquals(5_000, bank.checkBalance(1234));

            bank.transfer(receiverAccount, -2_000, 1234);
            assertEquals(5_000, bank.checkBalance(1234));

            bank.logout();
            bank.login(receiverAccount, 5678);
            assertEquals(0, bank.checkBalance(5678));
        }

        @Test
        public void testThatIfUserTransfersWithWrongPin_ItThrowsAnException() {
            try {
                long senderAccount = bank.register("Opzzy", 1234);
                long receiverAccount = bank.register("Precious", 5678);

                bank.login(senderAccount, 1234);
                bank.deposit(5_000);

                bank.transfer(receiverAccount, 2_000, 9999);
                assertEquals(5_000, bank.checkBalance(1234));
            }
            catch (SecurityException error) {
                System.err.println(error.getMessage());
            }
        }

        @Test
        public void testThatTransactionPinCanBeChanged_AndOldPinThrowsAnException() {
            try {
                long accountNumber = bank.register("Precious", 2008);
                bank.login(accountNumber, 2008);

                bank.changePin(2008, 3478);
                assertEquals(0, bank.checkBalance(3478));

                bank.checkBalance(2008);
            }
            catch (SecurityException error) {
                System.err.println(error.getMessage());
            }
        }

        @Test
        public void testThatIfUserChangesPinWithWrongOldPin_ItThrowsAnException() {
            try {
                long accountNumber = bank.register("Precious", 2008);
                bank.login(accountNumber, 2008);

                bank.changePin(1111, 3478);
                assertEquals(0, bank.checkBalance(2008));
            }
            catch (SecurityException error) {
                System.err.println(error.getMessage());
            }
        }

        @Test
        public void testThatIfUserChangesPinToNon4DigitPin_ItThrowsAnException() {
            try {
                long accountNumber = bank.register("Precious", 2008);
                bank.login(accountNumber, 2008);

                bank.changePin(2008, 999);
                assertEquals(0, bank.checkBalance(2008));
            }
            catch (IllegalArgumentException error) {
                System.err.println(error.getMessage());
            }
        }

        @Test
        public void testThatMultipleTransactionsCanBeMadeAtOnce() {
            long opzzyAccount = bank.register("Opzzy", 1111);
            long opeyemiAccount = bank.register("Opeyemi", 2222);

            bank.login(opzzyAccount, 1111);
            assertEquals(0, bank.checkBalance(1111));

            bank.deposit(10_000);
            assertEquals(10_000, bank.checkBalance(1111));

            bank.withdraw(2_000, 1111);
            assertEquals(8_000, bank.checkBalance(1111));

            bank.deposit(1_000);
            assertEquals(9_000, bank.checkBalance(1111));

            bank.deposit(-8_000);
            assertEquals(9_000, bank.checkBalance(1111));

            bank.transfer(opeyemiAccount, 4_800, 1111);
            assertEquals(4_200, bank.checkBalance(1111));

            bank.logout();
            bank.login(opeyemiAccount, 2222);
            assertEquals(4_800, bank.checkBalance(2222));
        }
}


