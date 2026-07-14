import java.util.Scanner; 
class Account { 
    String name; 
    int accountNumber; 
    String accountType; 
    double balance; 
// Default Constructor 
Account() { 
    name = "Unknown"; 
    accountNumber = 0; 
    accountType = "Not Assigned"; 
    balance = 0.0; 
    System.out.println("Default Constructor Called"); 
} 
// Parameterized Constructor 
Account(String name, int accNo, String type, double bal) { 
    this.name = name; 
    this.accountNumber = accNo; 
    this.accountType = type; 
    this.balance = bal; 
    System.out.println("Parameterized Constructor Called"); 
} 
// Display method 
void display() { 
    System.out.println("\nAccount Holder: " + name); 
    System.out.println("Account Number: " + accountNumber); 
    System.out.println("Account Type: " + accountType); 
    System.out.println("Balance: " + balance); 
    System.out.println("---------------------------"); 
} 
// Deposit method 
void deposit(double amount) { 
    balance = balance + amount; 
    System.out.println(amount + " deposited successfully"); 
} 
// Withdraw method 
void withdraw(double amount) { 
    if (amount <= balance) { 
    balance = balance - amount; 
    System.out.println(amount + " withdrawn successfully"); 
    } else { 
    System.out.println("Insufficient Balance"); 
    } 
} 
// Finalize method 
@Override 
protected void finalize() { 
    System.out.println("Account closed for " + name); 
} 
} 
public class BankDemo { 
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        // Default constructor object 
        Account a1 = new Account(); 
        a1.display(); 
        // User input 
        System.out.println("\nEnter Account Holder Name:"); 
        String name = sc.nextLine(); 
        System.out.println("Enter Account Number:"); 
        int accNo = sc.nextInt(); 
        sc.nextLine(); 
        System.out.println("Enter Account Type:"); 
        String type = sc.nextLine(); 
        System.out.println("Enter Balance:"); 
        double bal = sc.nextDouble(); 
        // Parameterized constructor object 
        Account a2 = new Account(name, accNo, type, bal); 
        a2.display(); 
        // Deposit 
        System.out.println("Enter amount to deposit:"); 
        double dep = sc.nextDouble(); 
        a2.deposit(dep); 
        // Withdraw 
        System.out.println("Enter amount to withdraw:"); 
        double wd = sc.nextDouble(); 
        a2.withdraw(wd); 
        // Final display 
        a2.display(); 
        // Garbage Collection 
        a1 = null; 
        a2 = null; 
        System.gc(); 
        System.out.println("End of Program"); 
        sc.close(); 
    } 
}