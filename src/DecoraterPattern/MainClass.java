package DecoraterPattern;

public class MainClass {
    public static void main(String[]args)
    {
//        int cost=0;
        BasePizza pizza=new ExtraCheese(new Margherita());
        int cost=pizza.cost();
        System.out.println("your Pizza cost is "+cost);
    }
}
