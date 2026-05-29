import com.bankingsystem.Account;
import com.bankingsystem.BankAccount;
import com.bankingsystem.ClientDetails;
import com.bankingsystem.Loans;
import com.bankingsystem.SavingsAccount;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
/*
        // --- Encapsulation: ClientDetails uses private fields + public getters/setters ---
        ClientDetails client = new ClientDetails("Phil", "123 Main St", "phil@email.com", 0712345678L, true);
        System.out.println("Client: " + client.getName() + " | Employed: " + client.isEmployed());

        // Default constructor (no-arg)
        ClientDetails unknownClient = new ClientDetails();
        System.out.println("Default client name: " + unknownClient.getName());

        System.out.println();

        // --- Inheritance + Polymorphism: parent type (Account) holds child objects ---
        Account savings = new SavingsAccount("Phil", 100001L, 500.0, 1600);
        Account loan    = new Loans("Phil", 100002L, 10000.0, LocalDate.of(2025, 1, 15));

        // --- Method overriding: deposit/withdraw behave differently per class ---
        System.out.println("=== Savings Account ===");
        System.out.println("Account type: " + savings.getAccountType());
        savings.deposit(1000);    // adds to balance
        savings.withdraw(500);    // reduces balance
        System.out.println("Account number: " + savings.getAccountNumber());

        System.out.println();

        System.out.println("=== Loan Account ===");
        System.out.println("Account type: " + loan.getAccountType());
        loan.deposit(2000);       // pays off debt
        loan.withdraw(500);       // borrows more
        System.out.println("Account number: " + loan.getAccountNumber());

        System.out.println();

        // --- Static: shared across all instances, not tied to one object ---
        System.out.println("Total accounts created: " + BankAccount.getTotalAccounts());

        // --- Polymorphism: iterating an array of parent type ---
        System.out.println();
        System.out.println("=== All Accounts ===");
        Account[] accounts = { savings, loan };
        for (Account acc : accounts) {
            System.out.println(acc.getAccountType() + " | #" + acc.getAccountNumber() + " | Owner: " + acc.getNameOfAccount());
        }
        ClientDetails client = new ClientDetails();
     */

        ClientDetails clientInfo = new ClientDetails();  // Already assigned in the constructor.

        ClientDetails chloeDetails = new ClientDetails("chloe", "123 chocolate street", "chloe@@@@", 123456789L, true);

        chloeDetails.setAddress("Smarties street");


        System.out.println(chloeDetails.getAddress());

    }

}