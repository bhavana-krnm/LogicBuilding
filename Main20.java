interface VehicleControl{
    void start();
    void stop();
    void accelerate();
}
class Car implements VehicleControl{
    @Override
    public void start(){
        System.out.println("Car Started");
    }
    @Override
    public void stop(){
        System.out.println("Car Stopped");
    }
    @Override
    public void accelerate(){
        System.out.println("Car Speed Increased");
    }
}
class Bike implements VehicleControl{
    @Override
    public void start(){
        System.out.println("Bike Started");
    }
    @Override
    public void stop(){
        System.out.println("Bike Stopped");
    }
    @Override
    public void accelerate(){
        System.out.println("Bike Speed Increased");
    }
}
class ElectricScooter implements VehicleControl{
    @Override
    public void start(){
        System.out.println("Electric Scooter Started");
    }
    @Override
    public void stop(){
        System.out.println("Electric Scooter Stopped");
    }
    @Override
    public void accelerate(){
        System.out.println("Electric Scooter Speed Increased");
    }
}
public class Main20{
    public static void main(String[] args){
        VehicleControl v=new Car();
        v.start();
        v.accelerate();
        v.stop();

        v=new Bike();
        v.start();
        v.accelerate();
        v.stop();

        v=new ElectricScooter();
        v.start();
        v.accelerate();
        v.stop();
    }
}