class Notification{
    void sendNotification(){
        System.out.println("Sending Notification");
    }
}
class EmailNotification extends Notification{
    @Override
    void sendNotification(){
        System.out.println("Email Notification Sent");
    }
}
class SMSNotification extends Notification{
    @Override
    void sendNotification(){
        System.out.println("SMS Notification Sent");
    }
}
class PushNotification extends Notification{
    @Override
    void sendNotification(){
        System.out.println("Push Notification Sent");
    }
}
public class Main15{
    public static void main(String[] args){
        Notification n;

        n=new EmailNotification();
        n.sendNotification();

        n=new SMSNotification();
        n.sendNotification();

        n=new PushNotification();
        n.sendNotification();
    }
}