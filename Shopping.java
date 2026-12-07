import java.util.Scanner;

class Shopping{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter 5 products prices:");
        double p1=sc.nextDouble();
        double p2=sc.nextDouble();
        double p3=sc.nextDouble();
        double p4=sc.nextDouble();
        double p5=sc.nextDouble();
        System.out.println("Enter 5 products quantity:");
        int q1=sc.nextInt();
        int q2=sc.nextInt();
        int q3=sc.nextInt();
        int q4=sc.nextInt();
        int q5=sc.nextInt();
        double st=(p1*q1)+(p2*q2)+(p3*q3)+(p4*q4)+(p5*q5);
        double gst=st*0.18;
        double finalbill;
        if(st>3000){
            double dis=st*0.05;
            finalbill=(st+gst)-dis;
            System.out.println("Final Bill = "+finalbill);
        }
        else{
            finalbill=st+gst;
            System.out.println("Final Bill = "+finalbill);
        }
    }
}