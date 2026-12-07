class Payment{
    void processPayment(){
        System.out.println("Processing Payment");
    }
}
class UPIPayment extends Payment{
    String upiId;

    @Override
    void processPayment(){
        System.out.println("UPI ID: "+upiId);
        System.out.println("UPI Payment Successful");
    }
}
class CardPayment extends Payment{
    String cardNumber;

    @Override
    void processPayment(){
        System.out.println("Card Number: "+cardNumber);
        System.out.println("Card Payment Successful");
    }
}
class NetBankingPayment extends Payment{
    String bankName;

    @Override
    void processPayment(){
        System.out.println("Bank Name: "+bankName);
        System.out.println("Net Banking Payment Successful");
    }
}
public class Main16{
    public static void main(String[] args){
        Payment p;

        UPIPayment u=new UPIPayment();
        u.upiId="bhavana@upi";
        p=u;
        p.processPayment();

        CardPayment c=new CardPayment();
        c.cardNumber="123456789";
        p=c;
        p.processPayment();

        NetBankingPayment n=new NetBankingPayment();
        n.bankName="SBI";
        p=n;
        p.processPayment();
    }
}