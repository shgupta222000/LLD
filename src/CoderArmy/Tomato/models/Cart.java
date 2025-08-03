package CoderArmy.Tomato.models;

import java.util.ArrayList;
import java.util.List;

public class Cart {
    private Restaurant restaurant;
    private List<MenuItem>items =new ArrayList<>();

    public Cart()
    {
        restaurant=null;
    }
    public void addItem(MenuItem item){
        if(restaurant==null)
        {
            System.out.println("cart: set a resturant before adding to cart");
            return;
        }
        items.add(item);
    }
    public double getTotalCost()
    {
        double sum=0.0;
        for(MenuItem it :items)
        {
            sum+=it.getPrice();
        }
        return sum;
    }
    public boolean isEmpty()
    {
        return restaurant==null || items.isEmpty();
    }

    public void clear(){
        items.clear();
        restaurant=null;
    }

    public Restaurant getRestaurant() {
        return restaurant;
    }

    public void setRestaurant(Restaurant restaurant) {
        this.restaurant = restaurant;
    }

    public List<MenuItem> getItems() {
        return items;
    }

}
