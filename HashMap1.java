package HashMaps.HashMap1;
import java.util.HashMap;

public class HashMap1 
{
    public static void main(String[]args)
    {
        Apple macintosh   = new Apple ("Macintosh"   , "red"       , 5);
        Apple grannySmith = new Apple ("Granny Smith", "green"     , 10);
        Apple fuji        = new Apple ("Fuji"        , "dark green", 7);
        
        HashMap<String, Apple> apples = new HashMap<>();
        //apples.put()
        //apples.get()
        //apples.keySet()
        
        
        apples.put(macintosh.name, macintosh);
        apples.put(grannySmith.name, grannySmith);
        apples.put(fuji.name, fuji);
        
        /*
                key      |       value
        ------------------------------------
        "Macintosh"      |   macintosh
        "Granny Smith"   |   grannySmith
        "Fuji"           |   fuji
        */
        
        for (String name : apples.keySet())
        {
            System.out.println(name);
        }
        
        //each item in the collection: collection
        for (String eachName : apples.keySet())
        {                                      //apples.at("Macintosh")
            System.out.println(eachName + " (" + apples.get(eachName).quantity + " )");
        }
    }
}

class Apple
{
    String name;
    String colour;
    int quantity;
    
    Apple(String name, String colour, int quantity)
    {
        this.name = name;
        this.colour = colour;
        this.quantity = quantity;
    }
}