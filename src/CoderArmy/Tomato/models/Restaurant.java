package CoderArmy.Tomato.models;

import java.util.ArrayList;
import java.util.List;

public class Restaurant {
    private static int nextRestaurantId=0;
    private int restaurantID;
    private String name;
    private String location="";
    private List<MenuItem>menu = new ArrayList<>();

    public Restaurant(String name, String Location){
        this.name= name;
        this.location= location;

    }
    public void addMenuItem(MenuItem item)
    {
        menu.add(item);
    }
    public static int getNextRestaurantId() {
        return nextRestaurantId;
    }

    public static void setNextRestaurantId(int nextRestaurantId) {
        Restaurant.nextRestaurantId = nextRestaurantId;
    }

    public int getRestaurantID() {
        return restaurantID;
    }

    public void setRestaurantID(int restaurantID) {
        this.restaurantID = restaurantID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public List<MenuItem> getMenu() {
        return menu;
    }

}
