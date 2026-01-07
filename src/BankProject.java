import java.util.Scanner;

// Base class
abstract class Account {
    int accNo;
    String name;
    double balance;

    Account(int accNo, String name, double balance) {
        this.accNo = accNo;
        this.name = name;
        this.balance = balance;
    }

    abstract void deposit(double amt);
    abstract void withdraw(double amt);
    abstract void calculateInterest();
    
    void showInfo() {
        System.out.println("Account No : " + accNo);
        System.out.println("Name       : " + name);
        System.out.println("Balance    : " + balance);
    }
}

// Savings Account
class SavingsAccount extends Account {
    SavingsAccount(int accNo, String name, double balance) {
        super(accNo, name, balance);
    }

    @Override
    void deposit(double amt) {
        balance += amt;
    }

    @Override
    void withdraw(double amt) {
        if (balance - amt < 10000) {
            System.out.println("Minimum balance 10000 required");
        } else {
            balance -= amt;
            System.out.println("Withdraw Successful");
        }
    }

    @Override
    void calculateInterest() {
        balance += balance * 0.04;
        System.out.println("Interest Added for Savings Account");
    }
}

// Salary Account
class SalaryAccount extends Account {
    int inactiveMonths;

    SalaryAccount(int accNo, String name, double balance, int inactiveMonths) {
        super(accNo, name, balance);
        this.inactiveMonths = inactiveMonths;
    }

    @Override
    void deposit(double amt) {
        balance += amt;
    }

    @Override
    void withdraw(double amt) {
        if (inactiveMonths >= 2) {
            System.out.println("Salary account frozen");
        } else {
            balance -= amt;
            System.out.println("Withdraw Successful");
        }
    }

    @Override
    void calculateInterest() {
        System.out.println("No interest for Salary Account");
    }
}

// Current Account
class CurrentAccount extends Account {
    CurrentAccount(int accNo, String name, double balance) {
        super(accNo, name, balance);
    }

    @Override
    void deposit(double amt) {
        balance += amt;
    }

    @Override
    void withdraw(double amt) {
        if (amt > balance + 50000) {
            System.out.println("Overdraft limit exceeded");
        } else {
            balance -= amt;
            System.out.println("Withdraw Successful");
        }
    }

    @Override
    void calculateInterest() {
        System.out.println("No interest for Current Account");
    }
}

// Loan Account
class LoanAccount extends Account {
    LoanAccount(int accNo, String name, double balance) {
        super(accNo, name, -Math.abs(balance)); // balance stored negative
    }

    @Override
    void deposit(double amt) {
        balance += amt;
    }

    @Override
    void withdraw(double amt) {
        System.out.println("Cannot withdraw from Loan Account");
    }

    @Override
    void calculateInterest() {
        balance += balance * 0.06; // increases negative balance
        System.out.println("Interest Added for Loan Account");
    }
}

// Main Bank System
public class BankProject {
    static Account[] acc = new Account[10];
    static int count = 0;
    static Scanner sc = new Scanner(System.in);

    public static void createAccount() {
        System.out.print("Enter Account No: ");
        int no = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.println("1.Savings  2.Salary  3.Current  4.Loan");
        int ch = sc.nextInt();
        System.out.print("Enter Amount: ");
        double bal = sc.nextDouble();

        Account a = null;

        switch(ch) {
            case 1: a = new SavingsAccount(no, name, bal); break;
            case 2: 
                System.out.print("Inactive months: ");
                int months = sc.nextInt();
                a = new SalaryAccount(no, name, bal, months);
                break;
            case 3: a = new CurrentAccount(no, name, bal); break;
            case 4: a = new LoanAccount(no, name, bal); break;
            default: System.out.println("Invalid choice"); return;
        }

        acc[count++] = a;
        System.out.println("Account Created Successfully");
    }

    static Account findAccount(int accNo) {
        for (int i = 0; i < count; i++) {
            if (acc[i].accNo == accNo) return acc[i];
        }
        return null;
    }

    public static void main(String[] args) {
        while(true) {
            System.out.println("\n1.Create Account 2.Deposit 3.Withdraw 4.Calculate Interest 5.Show Account Info 6.End of Day Report 7.Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            if(choice == 7) break;

            switch(choice) {
                case 1: createAccount(); break;
                case 2:
                    System.out.print("Enter Account No: ");
                    Account dAcc = findAccount(sc.nextInt());
                    if(dAcc != null){
                        System.out.print("Enter Amount: ");
                        dAcc.deposit(sc.nextDouble());
                        System.out.println("Deposit Successful");
                    } else System.out.println("Account not found");
                    break;
                case 3:
                    System.out.print("Enter Account No: ");
                    Account wAcc = findAccount(sc.nextInt());
                    if(wAcc != null){
                        System.out.print("Enter Amount: ");
                        wAcc.withdraw(sc.nextDouble());
                    } else System.out.println("Account not found");
                    break;
                case 4:
                    System.out.print("Enter Account No: ");
                    Account iAcc = findAccount(sc.nextInt());
                    if(iAcc != null) iAcc.calculateInterest();
                    else System.out.println("Account not found");
                    break;
                case 5:
                    System.out.print("Enter Account No: ");
                    Account sAcc = findAccount(sc.nextInt());
                    if(sAcc != null) sAcc.showInfo();
                    else System.out.println("Account not found");
                    break;
                case 6:
                    System.out.println("\n--- END OF DAY REPORT ---");
                    for(int i=0;i<count;i++){
                        acc[i].showInfo();
                        System.out.println("---------------------");
                    }
                    break;
                default: System.out.println("Invalid Choice");
            }
        }
        System.out.println("Thank You");
    }
}

