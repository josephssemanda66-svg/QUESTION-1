package ramadhan.banking;

import ramadhan.banking.accounts.CurrentAccount;
import ramadhan.banking.accounts.SavingsAccount;
import ramadhan.banking.model.Customer;

public class Main {
    public static void main(String[] args) {
        Customer client = new Customer("Ramadhan Kato");

        SavingsAccount savings = new SavingsAccount("SV-8801", 350_000, 0.04);
        CurrentAccount current = new CurrentAccount("CV-4402", 75_000, 40_000);

        client.addAccount(savings);
        client.addAccount(current);

        savings.deposit(150_000);
        savings.withdraw(80_000);
        savings.addInterest();

        current.withdraw(95_000);

        System.out.println("╔══════════════════════════════════════════════════════╗");
        System.out.println("║       COMMUNITY BANK — ACCOUNT SUMMARY (RAMADHAN)    ║");
        System.out.println("╚══════════════════════════════════════════════════════╝");
        System.out.println("Client : " + client.getName());
        System.out.println("Accounts held : " + client.getAccounts().size());
        System.out.println("------------------------------------------------------");

        int index = 1;
        for (var account : client.getAccounts()) {
            System.out.printf("%d) %s%n", index++, account.generateStatement());
        }

        System.out.println("------------------------------------------------------");
        System.out.printf("Combined net worth : UGX %,.2f%n", client.totalWorth());
        System.out.println("Report generated successfully.");
    }
}
