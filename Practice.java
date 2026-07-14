// import java.util.Scanner;

class Account{
    int accountNumber;
    String accountHolderName;
    double accountBalance;
    String accountType;

    Account(){
        accountNumber = 0;
        accountHolderName = "";
        accountBalance = 0.0;
        accountType = "";
    }

    Account(int accountNumber, String accountHolderName, double accountBalance, String accountType){
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.accountBalance = accountBalance;
        this.accountType = accountType;
    }

    void displayAccountDetails(){
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder Name: " + accountHolderName);
        System.out.println("Account Balance: " + accountBalance);
        System.out.println("Account Type: " + accountType);
    }

    void deposit(double amount){
        accountBalance += amount;
        System.out.println("Deposited: " + amount);
    }

    void withdraw(double amount){
        if(amount <= accountBalance){
            accountBalance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance");
        }
    }
    
    protected void finalize(){
        System.out.println("Account object is being garbage collected");
    }
}


class IBM{
    void job(String qualification, int experience){
        if(qualification.equals("B.Tech") && experience >= 2){
            System.out.println("You are eligible for the job at IBM");
        } else {
            System.out.println("You are not eligible for the job at IBM");
        }
    }
}
class Naukari{
    static void apply(IBM imb, String qualification, int experience){
        imb.job(qualification, experience);
    }
}

class Engine{
    void start(){
        System.out.println("Engine started");
    }
}

class Car{
    Engine eng = new Engine();
    void startCar(){
        eng.start();
        System.out.println("Car started");
    }
}

class Teacher{
    String name;
    Teacher(String name){
        this.name = name;
    }
}

class College{
    Teacher teacher;
    College(Teacher teacher){
        this.teacher = teacher;
    }
    void showTeacher(){
        System.out.println("Teacher Name: " + teacher.name);
    }
}

class Library{
    void issueBook(){
        System.out.println("Book issued from the library");
    }
}

class Reader{
    void useLibrary(Library lib){
        lib.issueBook();
    }
}

public class Practice {
    public static void main(String[] args) {
        // Scanner sc = new Scanner(System.in);
        // Account acc1 = new Account();
        // acc1.displayAccountDetails();

        // System.out.print("Enter Account Number: "); 
        // int accountNumber = sc.nextInt();
        // sc.nextLine(); // Consume the newline character
        // System.out.print("Enter Account Holder Name: ");
        // String accountHolderName = sc.nextLine();
        // System.out.print("Enter Account Balance: ");
        // double accountBalance = sc.nextDouble();
        // sc.nextLine(); // Consume the newline character
        // System.out.print("Enter Account Type: ");
        // String accountType = sc.nextLine();

        // Account acc2 = new Account(accountNumber, accountHolderName, accountBalance, accountType);
        // acc2.displayAccountDetails();

        // acc2.deposit(500.0);
        // acc2.withdraw(200.0);       
        // acc2.displayAccountDetails();

        // acc1 = null; // Dereference acc1 to make it eligible for garbage collection
        // acc2 = null; // Dereference acc2 to make it eligible for garbage collection
        // System.gc(); // Suggest garbage collection
        // sc.close();
        // System.err.println("End of Program");

        // IBM ibm = new IBM();
        // Naukari.apply(ibm, "B.Tech", 3);


    }
}
