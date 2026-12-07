import java.util.Scanner;

public class TrainTicket {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Passenger Age: ");
        int age=sc.nextInt();
        System.out.print("Enter Distance (km): ");
        double distance = sc.nextDouble();
        sc.nextLine();
        System.out.print("Enter Train Class (General/Sleeper/AC): ");
        String trainClass = sc.nextLine();
        double rate = 0;

        if (trainClass.equalsIgnoreCase("General"))
            rate = 1;
        else if (trainClass.equalsIgnoreCase("Sleeper"))
            rate = 2;
        else if (trainClass.equalsIgnoreCase("AC"))
            rate = 3;

        double fare = distance * rate;

        if (age >= 60) {
            fare = fare - (fare * 0.20);
        }

        System.out.println("Final Fare = " + fare);
    }
}
