class ATM{
    int accountNumber;
    private int pin;
    private double balance;

    ATM(int accountNumber,int pin,double balance){
        this.accountNumber=accountNumber;
        this.pin=pin;
        this.balance=balance;
    }

    boolean verifyPin(int enteredPin){
        return pin==enteredPin;
    }

    void withdraw(int enteredPin,double amount){
        if(verifyPin(enteredPin)){
            if(amount>0&&amount<=balance){
                balance-=amount;
                System.out.println("Withdrawal Successful: "+amount);
            }else{
                System.out.println("Invalid withdrawal amount");
            }
        }else{
            System.out.println("Invalid PIN");
        }
    }

    void balanceEnquiry(int enteredPin){
        if(verifyPin(enteredPin)){
            System.out.println("Available Balance: "+balance);
        }else{
            System.out.println("Invalid PIN");
        }
    }
}

public class Main4{
    public static void main(String[] args){
        ATM a1=new ATM(101,1234,10000);
        ATM a2=new ATM(102,5678,15000);

        a1.withdraw(1234,2000);
        a1.balanceEnquiry(1234);

        a2.withdraw(5678,5000);
        a2.balanceEnquiry(5678);
    }
}