import java.util.ArrayList;
class MenuItem{
    private int itemId;
    private String itemName;
    private double price;

    MenuItem(int itemId,String itemName,double price){
        this.itemId=itemId;
        this.itemName=itemName;
        this.price=price;
    }
    public double getPrice(){
        return price;
    }
    public String getItemName(){
        return itemName;
    }
}
class Customer{
    private int customerId;
    private String customerName;

    Customer(int customerId,String customerName){
        this.customerId=customerId;
        this.customerName=customerName;
    }
    public String getCustomerName(){
        return customerName;
    }
}
class Order{
    private ArrayList<MenuItem> items=new ArrayList<>();

    void addItem(MenuItem item){
        items.add(item);
    }
    double calculateTotal(){
        double total=0;
        for(MenuItem item:items){
            total+=item.getPrice();
        }
        return total;
    }
    double calculateDiscount(){
        double total=calculateTotal();
        if(total>=1000){
            return total*0.10;
        }
        return 0;
    }
    void displayOrder(Customer c){
        System.out.println("Customer: "+c.getCustomerName());
        System.out.println("Ordered Items:");
        for(MenuItem item:items){
            System.out.println(item.getItemName()+" - "+item.getPrice());
        }
        double total=calculateTotal();
        double discount=calculateDiscount();
        System.out.println("Total Bill: "+total);
        System.out.println("Discount: "+discount);
        System.out.println("Final Bill: "+(total-discount));
    }
}
class Restaurant{
    void placeOrder(Order order,Customer customer){
        System.out.println("Order Placed Successfully");
        order.displayOrder(customer);
    }
}
public class Main25{
    public static void main(String[] args){
        MenuItem m1=new MenuItem(1,"Pizza",500);
        MenuItem m2=new MenuItem(2,"Burger",300);
        MenuItem m3=new MenuItem(3,"Biryani",400);

        Customer c=new Customer(101,"Bhavana");

        Order o=new Order();
        o.addItem(m1);
        o.addItem(m2);
        o.addItem(m3);

        Restaurant r=new Restaurant();
        r.placeOrder(o,c);
    }
}