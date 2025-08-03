package JavaMaster.oops_basic;

public class Person {
    String name;
    int age;
    String city;
    public Person(String name, int age, String city)
    {
        this.age=age;
        this.name=name;
        this.city=city;
    }
    public void introduce()
    {
        System.out.println("Hi, I'm "+name +",and I'm"+age+"year old and I live in "+city);

    }

    public static void main(String[] args) {
        Person p = new Person("Manish", 25,"gurgaon");
        Person c =new Person("shubham",24,"varanasi");

        p.introduce();
        c.introduce();
    }
}
