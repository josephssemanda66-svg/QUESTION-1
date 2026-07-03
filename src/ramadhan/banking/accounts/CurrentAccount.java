package ramadhan.banking.accounts;

public class CurrentAccount extends Account {
    private double overdraft;

    public CurrentAccount(String accountNo, double opening, double overdraft) {
        super(accountNo, opening);
        this.overdraft = overdraft;
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            return false;
        }
        if (balance - amount < -overdraft) {
            return false;
        }
        balance -= amount;
        return true;
    }

    public double getOverdraft() {
        return overdraft;
    }

    @Override
    public String generateStatement() {
        return String.format(
                "[CURRENT] %s | balance=UGX %.2f | overdraftCap=UGX %.2f",
                accountNo, balance, overdraft);
    }
}
