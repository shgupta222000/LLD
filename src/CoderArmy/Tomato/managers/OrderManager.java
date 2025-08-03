package CoderArmy.Tomato.managers;

import CoderArmy.Tomato.models.Order;

import java.util.ArrayList;
import java.util.List;

public class OrderManager {
    private List<Order> orders =new ArrayList<>();
    private static OrderManager instance =null;
    private OrderManager(){
        //private Constructer
    }
    public static OrderManager getInstance(){
        if(instance == null){
            instance = new OrderManager();
        }
        return instance;
    }

    public void addOrder(Order order ){
        orders.add(order);
    }
    public void listOrders(){
        System.out.println("\n -----ALL ORDERS-----");
        for(Order order :orders)
        {
            System.out.println(order.getType()+" Order for "+order.getUser().getName()
                                + " | Total: Rs. "+ order.getTotal()
                                + " | At: "+order.getScheduled());
        }
    }
}
