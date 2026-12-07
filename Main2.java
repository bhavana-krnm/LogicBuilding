class Product{
    int productId;
    String name;
    double price;
    int quantity;

    Product(int productId,String name,double price,int quantity){
        this.productId=productId;
        this.name=name;
        this.price=price;
        this.quantity=quantity;
    }

    void generateBill(){
        double totalPrice=price*quantity;
        double discount=0;
        if(quantity>=10){
            discount=totalPrice*0.10;
        }else if(quantity>=5){
            discount=totalPrice*0.05;
        }
        double finalPrice=totalPrice-discount;

        System.out.println("Product ID: "+productId);
        System.out.println("Name: "+name);
        System.out.println("Price: "+price);
        System.out.println("Quantity: "+quantity);
        System.out.println("Total Price: "+totalPrice);
        System.out.println("Discount: "+discount);
        System.out.println("Final Price: "+finalPrice);
    }
}

public class Main2{
    public static void main(String[] args){
        Product p1=new Product(101,"Laptop",50000,10);
        Product p2=new Product(102,"Mouse",500,5);

        p1.generateBill();
        p2.generateBill();
    }
}