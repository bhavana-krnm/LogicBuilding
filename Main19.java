interface PaymentGateway{
    void makePayment();
    void refundPayment();
}
class UPI implements PaymentGateway{
    String upiId="bhavana@upi";
    double amount=1500;
    @Override
    public void makePayment(){
        System.out.println("UPI Payment Successful");
        System.out.println("UPI ID: "+upiId);
        System.out.println("Amount: "+amount);
    }
    @Override
    public void refundPayment(){
        System.out.println("UPI Refund Successful");
        System.out.println("Refund Amount: "+amount);
    }
}
class CreditCard implements PaymentGateway{
    String cardNumber="123456789";
    double amount=2000;
    @Override
    public void makePayment(){
        System.out.println("Credit Card Payment Successful");
        System.out.println("Card Number: "+cardNumber);
        System.out.println("Amount: "+amount);
    }
    @Override
    public void refundPayment(){
        System.out.println("Credit Card Refund Successful");
        System.out.println("Refund Amount: "+amount);
    }
}
class DebitCard implements PaymentGateway{
    String cardNumber="987654321";
    double amount=1000;
    @Override
    public void makePayment(){
        System.out.println("Debit Card Payment Successful");
        System.out.println("Card Number: "+cardNumber);
        System.out.println("Amount: "+amount);
    }
    @Override
    public void refundPayment(){
        System.out.println("Debit Card Refund Successful");
        System.out.println("Refund Amount: "+amount);
    }
}
public class Main19{
    public static void main(String[] args){
        PaymentGateway p=new UPI();
        p.makePayment();
        p.refundPayment();

        p=new CreditCard();
        p.makePayment();
        p.refundPayment();

        p=new DebitCard();
        p.makePayment();
        p.refundPayment();
    }
}