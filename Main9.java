class Vehicle{
    String vehicleNumber,brand;
    double rentalPrice;

    Vehicle(String no,String b,double price){
        vehicleNumber=no;
        brand=b;
        rentalPrice=price;
    }
}

class Car extends Vehicle{
    String fuelType;

    Car(String no,String b,double price,String fuel){
        super(no,b,price);
        fuelType=fuel;
    }

    void display(int days){
        System.out.println("Car: "+vehicleNumber);
        System.out.println("Brand: "+brand);
        System.out.println("Fuel Type: "+fuelType);
        System.out.println("Total Rent: "+(rentalPrice*days));
    }
}

class Bike extends Vehicle{
    int engineCC;

    Bike(String no,String b,double price,int cc){
        super(no,b,price);
        engineCC=cc;
    }

    void display(int days){
        System.out.println("Bike: "+vehicleNumber);
        System.out.println("Brand: "+brand);
        System.out.println("Engine CC: "+engineCC);
        System.out.println("Total Rent: "+(rentalPrice*days));
    }
}

class Bus extends Vehicle{
    int capacity;

    Bus(String no,String b,double price,int seats){
        super(no,b,price);
        capacity=seats;
    }

    void display(int days){
        System.out.println("Bus: "+vehicleNumber);
        System.out.println("Brand: "+brand);
        System.out.println("Capacity: "+capacity);
        System.out.println("Total Rent: "+(rentalPrice*days));
    }
}

public class Main9{
    public static void main(String[] args){
        Car car=new Car("AP05AB1234","Hyundai",2500,"Petrol");
        Bike bike=new Bike("AP05CD5678","Yamaha",800,150);
        Bus bus=new Bus("AP05EF9012","Tata",6000,40);

        car.display(3);
        bike.display(2);
        bus.display(1);
    }
}