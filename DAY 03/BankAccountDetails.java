
class BankAccount {


    private int accNumber;
    private String accHolder;
    private double balance;


    void setAccNumber(int accNumber) {
        this.accNumber = accNumber;
    }

    void setAccHolder(String accHolder) {
        this.accHolder = accHolder;
    }

    void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("Balance cannot be negative");
        }
    }


    int getAccNumber() {
        return accNumber;
    }

    String getAccHolder() {
        return accHolder;
    }

    double getBalance() {
        return balance;
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Amount deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount");
        }
    }
    void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount");
        }
        else if (amount > balance) {
            System.out.println("Insufficient balance");
        }
        else {
            balance = balance - amount;
            System.out.println("Amount withdrawn: " + amount);
        }
    }

    void display() {
        System.out.println("Account Number: " + getAccNumber());
        System.out.println("Account Holder: " + getAccHolder());
        System.out.println("Balance: " + getBalance());
    }
}

public class BankAccountDetails {
    public static void main(String[] args) {

        BankAccount b1 = new BankAccount();

        
        b1.setAccNumber(101);
        b1.setAccHolder("Deepak");
        b1.setBalance(5000);

    
        b1.display();

        System.out.println("--------------------");

    
        b1.deposit(2000);
        b1.withdraw(1500);

        System.out.println("--------------------");

    
        System.out.println("Final Balance: " + b1.getBalance());

    
        b1.withdraw(10000);
    }
}
