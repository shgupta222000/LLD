package JavaMaster.oops_basic.Inheritance;

//Goal: Practice extends, super, and access to inherited fields/methods.

class Shape{
    String color;

    public Shape(String color)
    {
        this.color=color;
    }
    public void display()
    {
        System.out.println("shape color :"+ color);
    }
}
class Circle extends Shape {
    double radius;

    public Circle(double radius, String color)
    {
        super(color);
        this.radius=radius;

    }
    public void Area()
    {
        System.out.println("Area of Circle: "+ (Math.PI*radius*radius));
    }
}

public class ShapeInheritance {
    public static void main(String[] args) {
        Circle c=new Circle(5.0,"red");
        c.display();
        c.Area();
    }
}
