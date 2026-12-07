class BankAccount{
    int accountNumber;
    String accountHolderName;
    double balance;

    BankAccount(int accountNumber,String accountHolderName,double balance){
        this.accountNumber=accountNumber;
        this.accountHolderName=accountHolderName;
        this.balance=balance;
    }

    void deposit(double amount){
        if(amount>0){
            balance+=amount;
            System.out.println("Deposited: "+amount);
        }else{
            System.out.println("Invalid deposit amount");
        }
    }

    void withdraw(double amount){
        if(amount<=0){
            System.out.println("Invalid withdrawal amount");
        }else if(amount<=balance){
            balance-=amount;
            System.out.println("Withdrawn: "+amount);
        }else{
            System.out.println("Insufficient balance!");
        }
    }

    void displayBalance(){
        System.out.println("Account Number: "+accountNumber);
        System.out.println("Account Holder: "+accountHolderName);
        System.out.println("Available Balance: "+balance);
    }
}

public class Bank{
    public static void main(String[] args){
        BankAccount acc1=new BankAccount(101,"Bhavana",5000);
        BankAccount acc2=new BankAccount(102,"Komala",3000);

        acc1.deposit(2000);
        acc1.withdraw(1000);
        acc1.displayBalance();

        acc2.deposit(1000);
        acc2.withdraw(5000);
        acc2.displayBalance();
    }
}