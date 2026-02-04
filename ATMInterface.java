import java.util.Scanner;

// bank account
class BankAccount
{
    // to store current balance
    private double balance;

    BankAccount(double initialbalance)
    {
        balance=initialbalance;
    }

    public double checkBalance()
    {
        return balance;
    }

    // method to deposit money
    
    public void deposit(double amount)
    {
        if(amount > 0)
        {
            balance= balance + amount; // to add balance
            System.out.println("Amount deposited successfully");
        }
        else 
        {
            System.out.println("Invalid amount");
        }
    }
    // to withdraw

    public void withdraw(double amount)
    {
        if(amount <= balance && amount > 0)
        {
            balance = balance - amount;
            System.out.println("Withdrawl successful \nplease collect your cash");
        }
        else
        {
            System.out.println("Insufficient balance");
        }
    }
}

// ATM machine

class ATM
{
    private BankAccount userAccount; //atm is coonected to backaccount

    private Scanner sc = new Scanner(System.in);

    ATM(BankAccount account)
    {
        userAccount=account;
    }

    // atm operations
    public void start()
    {
        int choice;

        do
        {
            System.out.println("\n-----ATM MENU-----");
            System.out.println("1.Check Balance");
            System.out.println("2.Deposit");
            System.out.println("3.withdraw");
            System.out.println("4.Exit");
            System.out.println("Enter your choice ");

            choice=sc.nextInt();

            switch(choice)
            {
                case 1:
                    System.out.println("Current balance : "+userAccount.checkBalance());
                    break;

                case 2:
                    System.out.println("Enter amount to deposit : ");
                    double depositAmount=sc.nextInt();
                    userAccount.deposit(depositAmount);
                    break;

                case 3:
                    System.out.println("Enter amount to withdraw : ");
                    double withdrawAmount=sc.nextInt();
                    userAccount.withdraw(withdrawAmount);
                    break;

                case 4:
                    System.out.println("Thanks for using the ATM");
                    break;

                default:
                    System.out.println
                    ("invalid option.Try again");
            }
        }while(choice != 4);
    }
}

// to run program

public class ATMInterface
{
    public static void main(String [] args)
    {
        // create bank account with balance 1000

        BankAccount account = new BankAccount(1000);

        ATM atmMachine = new ATM(account);

        // to start the ATM System
        atmMachine.start();
    }
}