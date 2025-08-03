package JavaMaster.oops_basic;

//Task: Create a Car class and a Garage class.
//
//Car: model, brand, year
//
//Garage: addCar(Car c), listCars()
//
//Bonus: Use an array or ArrayList to hold cars.

import java.util.ArrayList;

class Car{
    String model;
    String brand;
    int year;
    public Car(String model, String brand, int year)
    {
        this.brand=brand;
        this.model=model;
        this.year=year;
    }
    public String getInfo()
    {
        return brand +" "+ model + " "+ year;
    }
}
class Gaarage{
    private ArrayList<Car> cars;

    public Gaarage() {
       cars= new ArrayList<>();
    }
    public void addCar(Car c)
    {
        cars.add(c);
        System.out.println("Added: "+ c.getInfo());
    }
    public void listCar()
    {
        System.out.println("cars in Garage");

        for(Car car: cars)
        {
            System.out.println("-" + car.getInfo());
        }
    }
}

public class CarGarage {public static void main(String[] args) {
    Gaarage garage =new Gaarage();Car car1 =new Car("Toyota","xyz",2000);Car car2 = new Car("Honda", "Civic", 2018);
    Car car3 = new Car("Tesla", "Model 3", 2022);garage.addCar(car1);
    garage.addCar(car2);
    garage.addCar(car3);

    garage.listCar();
}

}


