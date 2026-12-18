import Ewallet.model.Account;
import Ewallet.service.impl.AccountServiceImpl;

public final class WalletChecks {
    private static void check(boolean condition, String scenario) {
        if (!condition) {
            throw new AssertionError(scenario);
        }
    }

    public static void main(String[] args) {
        AccountServiceImpl wallet = new AccountServiceImpl();
        Account from = new Account("Alice", "DemoOnly1!");
        Account to = new Account("Bob", "DemoOnly2!");
        check(wallet.createAccount(from), "First account");
        check(wallet.createAccount(to), "Second account");
        check(!wallet.createAccount(new Account("alice", "DemoOnly3!")), "Duplicate username");

        check(wallet.deposit(from, 100), "Deposit");
        check(wallet.transfer(from, to, 35), "Transfer");
        check(wallet.checkBalance(from) == 65, "Sender balance");
        check(wallet.checkBalance(to) == 35, "Recipient balance");

        check(!wallet.transfer(from, to, 66), "Reject transfer above available balance");
        check(!wallet.withdraw(to, 36), "Reject withdrawal above available balance");
        check(wallet.checkBalance(from) == 65 && wallet.checkBalance(to) == 35,
                "Rejected operations must preserve both balances");
        System.out.println("Wallet checks passed.");
    }
}
