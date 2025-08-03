package CoderArmy.Tomato.factories;

import CoderArmy.Tomato.models.*;
import CoderArmy.Tomato.strategies.PaymentStrategy;

import java.util.List;

public class ScheduledOrderFactory implements OrderFactory{
    private String scheduledTime;
    public ScheduledOrderFactory(String scheduledTime)
    {
        this.scheduledTime=scheduledTime;
    }

    @Override
    public Order createOrder(User user, Cart cart, Restaurant restaurant, List<MenuItem> menuItems, PaymentStrategy paymentStrategy, double totalCost, String orderType) {
        Order order=null;
        if(orderType.equals("Delivery")){
            DeliveryOrder deliveryOrder = new DeliveryOrder();
            deliveryOrder.setUserAddress(user.getAddress());
            order = deliveryOrder;
        }else{
            PickupOrder pickupOrder = new PickupOrder();
            pickupOrder.setRestaurantAddress(restaurant.getLocation());
            order =pickupOrder;
        }

        order.setUser(user);
        order.setRestaurant(restaurant);
        order.setItems(menuItems);
        order.setPaymentStrategy(paymentStrategy);
        order.setScheduled(scheduledTime);
        order.setTotal(totalCost);
        return order;
    }
}
