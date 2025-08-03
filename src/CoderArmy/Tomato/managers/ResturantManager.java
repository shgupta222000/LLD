package CoderArmy.Tomato.managers;

import CoderArmy.Tomato.models.Restaurant;

import java.util.ArrayList;
import java.util.List;

public class ResturantManager {
    List<Restaurant> resturants = new ArrayList<>();
    private static ResturantManager instance =null;

    private ResturantManager(){
        //private constructer
    }

    public static ResturantManager getInstance()
    {
        if(instance==null)
        {
            instance= new ResturantManager();
        }
        return instance;
    }
    public void addResturant(Restaurant r)
    {
        resturants.add(r);
    }

    public List<Restaurant>searchByLocation(String loc){
        List<Restaurant>result = new ArrayList<>();
        loc=loc.toLowerCase();
        for(Restaurant r :resturants)
        {
            String r1 = r.getLocation().toLowerCase();
            if(r1.equals(loc)){
                result.add(r);
            }
        }
        return result;
    }
}
