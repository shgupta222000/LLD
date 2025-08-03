package JavaMaster.oops_basic.Inheritance;
//Create a base class Animal and override its method in Dog.

class Animal {
    public void Speak()
    {
        System.out.println("The animal speak language");
    }

}

class Dog extends Animal{
    @Override
    public void Speak()
    {
        System.out.println("The dog Barks");
    }
}
public class AnimalOverride {
    public static void main(String[] args) {
        Animal generic =new Animal();
        generic.Speak();
        Animal dog = new Dog();
        dog.Speak();
    }
}
