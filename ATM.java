import java.util.Scanner;

public class ATM {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter account balance:");
        double balance=sc.nextDouble();
        System.out.println("Enter withdrawal amount:");
        double amount=sc.nextDouble();
        double minBalance=1000.0;
        if(amount<=0){
            System.out.println("Inavalid Withdrawal Amount!");
        }
        else if(balance<amount){
            System.out.println("Insufficient funds!");
        }
        else if((balance-amount)<minBalance){
            System.out.println("Minimun Balance Required!");
        }
        else{
            balance=balance-amount;
            System.out.println("Withdrawal Successful!");
            System.out.println("Remaining Balance = "+balance);
        }
    }
}
