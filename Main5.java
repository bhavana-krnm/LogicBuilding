class MobileRecharge{
    private String mobileNumber;
    private String operator;
    private double rechargeAmount;
    private int validity;

    MobileRecharge(String mobileNumber,String operator){
        if(mobileNumber.matches("[6-9][0-9]{9}")){
            this.mobileNumber=mobileNumber;
        }else{
            System.out.println("Invalid Mobile Number");
        }
        this.operator=operator;
    }

    void recharge(double amount,int validity){
        if(mobileNumber!=null&&amount>0&&validity>0){
            rechargeAmount+=amount;
            this.validity=validity;
            System.out.println("Recharge Successful");
            System.out.println("Mobile Number: "+mobileNumber);
            System.out.println("Operator: "+operator);
            System.out.println("Recharge Amount: "+amount);
            System.out.println("Validity: "+validity+" days");
        }else{
            System.out.println("Invalid Recharge Details");
        }
    }
}

public class Main5{
    public static void main(String[] args){
        MobileRecharge m1=new MobileRecharge("9876543210","Jio");
        MobileRecharge m2=new MobileRecharge("8765432109","Airtel");

        m1.recharge(299,28);
        m2.recharge(199,24);
    }
}