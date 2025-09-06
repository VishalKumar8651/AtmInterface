import model.Account;
import service.ATMService;
import util.ConsoleHelper;

public class Main {
    public static void main(String[] args) {
        ATMService service = new ATMService();
        System.out.println("Welcome to ATM Interface");

        String accNum = ConsoleHelper.readString("Enter Account Number: ");
        String pin = ConsoleHelper.readString("Enter 4-digit PIN: ");

        Account acc = service.authenticate(accNum, pin);
        if (acc == null) {
            System.out.println("Invalid credentials.");
            return;
        }

        while (true) {
            System.out.println("\n1. Check Balance\n2. Deposit\n3. Withdraw\n4. Change PIN\n5. Exit");
            int choice = ConsoleHelper.readInt("Choose an option: ");

            switch (choice) {
                case 1:
                    System.out.println("Balance: ₹" + service.checkBalance(acc));
                    break;
                case 2:
                    double dep = ConsoleHelper.readDouble("Enter amount to deposit: ");
                    if (service.deposit(acc, dep))
                        System.out.println("Deposit successful.");
                    else
                        System.out.println("Deposit failed.");
                    break;
                case 3:
                    double wd = ConsoleHelper.readDouble("Enter amount to withdraw: ");
                    if (service.withdraw(acc, wd))
                        System.out.println("Withdrawal successful.");
                    else
                        System.out.println("Insufficient balance or invalid amount.");
                    break;
                case 4:
                    String newPin = ConsoleHelper.readString("Enter new 4-digit PIN: ");
                    if (service.changePin(acc, newPin))
                        System.out.println("PIN changed successfully.");
                    else
                        System.out.println("PIN must be 4 digits.");
                    break;
                case 5:
                    System.out.println("Thank you for using our ATM.");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
