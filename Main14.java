class EmployeeBonus{
    double calculateBonus(double salary,int rating){
        return salary*rating*0.10;
    }

    double calculateBonus(double salary,double experience){
        return salary*experience*0.05;
    }

    double calculateBonus(double salary,int rating,int experience){
        return salary*rating*0.10+salary*experience*0.05;
    }
}

public class Main14{
    public static void main(String[] args){
        EmployeeBonus e=new EmployeeBonus();

        System.out.println("Bonus based on rating: "+e.calculateBonus(30000,4));
        System.out.println("Bonus based on experience: "+e.calculateBonus(30000,5.0));
        System.out.println("Bonus based on rating and experience: "+e.calculateBonus(30000,4,5));
    }
}