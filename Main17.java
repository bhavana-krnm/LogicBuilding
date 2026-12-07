class Shape{
    void area(){
        System.out.println("Calculating Area");
    }
}
class Circle extends Shape{
    double radius=5;
    @Override
    void area(){
        System.out.println("Circle Area: "+(3.14*radius*radius));
    }
}
class Rectangle extends Shape{
    double length=10,breadth=5;
    @Override
    void area(){
        System.out.println("Rectangle Area: "+(length*breadth));
    }
}
class Triangle extends Shape{
    double base=8,height=6;
    @Override
    void area(){
        System.out.println("Triangle Area: "+(0.5*base*height));
    }
}
public class Main17{
    public static void main(String[] args){
        Shape s=new Circle();
        s.area();

        s=new Rectangle();
        s.area();

        s=new Triangle();
        s.area();
    }
}