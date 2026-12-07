class DigitalWallet{
    int userId;
    String username;
    double balance;

    DigitalWallet(int userId,String username,double balance){
        this.userId=userId;
        this.username=username;
        this.balance=balance;
    }

    void addMoney(double amount){
        if(amount>0){
            balance=balance+amount;
            System.out.println("Money Added Successfully");
        }else{
            System.out.println("Invalid Amount");
        }
    }

    void makePayment(double amount){
        if(amount>0&&amount<=balance){
            balance=balance-amount;
            System.out.println("Payment Successful");
        }else{
            System.out.println("Insufficient Balance");
        }
    }

    void display(){
        System.out.println("User ID: "+userId);
        System.out.println("Username: "+username);
        System.out.println("Wallet Balance: "+balance);
    }
}

public class Main7{
    public static void main(String[] args){
        DigitalWallet w1=new DigitalWallet(101,"Bhavana",5000);
        DigitalWallet w2=new DigitalWallet(102,"Komala",3000);

        w1.addMoney(1000);
        w1.makePayment(2000);
        w1.display();

        w2.addMoney(500);
        w2.makePayment(4000);
        w2.display();
    }
}