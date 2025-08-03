package JavaMaster.oops_basic.Inheritance;
/*
Base: Vehicle (brand, speed)

Derived: Car, Bike

Override a method like startEngine() and add specific fields.*/

abstract class Vehicle{
    String brand ;
    int speed;
    public Vehicle(String brand, int speed)
    {
        this.brand= brand;
        this.speed=speed;
    }
    public void displayInfo()
    {
        System.out.println("brand"+brand+"and Speed :"+speed);
    }
    public abstract void startEngine();
    public abstract void stopEngine();
}

class Car extends Vehicle{
    int seats;
    public Car(String brand, int speed,int seats) {
        super(brand, speed);
        this.seats=seats;
    }
    @Override
    public void startEngine()
    {
        System.out.println("Car Engine Started");
    }

    @Override
    public void stopEngine() {
        System.out.println("Car engine stopped.");
    }

    public void playMusic()
    {
        System.out.println("Music in car started playing");
    }

}

class Bike extends Vehicle{

    boolean hasHelmet;

    public Bike(String brand ,int speed,boolean hasHelmet)
    {
        super(brand, speed);
        this.hasHelmet=hasHelmet;
    }
    public void doWheelie(){
        System.out.println("On Bike Wheelieng");
    }

    @Override
    public void startEngine() {
        System.out.println("Bike engine start.");
    }

    @Override
    public void stopEngine() {
        System.out.println("Bike engine stopped.");
    }
}
public class RealWorldSystem {

    public static void main(String[] args) {
        Vehicle myCar = new Car("Toyota", 180, 5);
        Vehicle myBike = new Bike("Yamaha", 120, true);

        // Using polymorphism
        myCar.startEngine();
        myCar.displayInfo();
        ((Car) myCar).playMusic();  // Downcasting to call subclass method
        myCar.stopEngine();

        System.out.println();

        myBike.startEngine();
        myBike.displayInfo();
        ((Bike) myBike).doWheelie();  // Downcasting
        myBike.stopEngine();
    }

}
