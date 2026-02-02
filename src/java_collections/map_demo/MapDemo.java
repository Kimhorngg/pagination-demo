package java_collections.map_demo;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class MapDemo {
    public static void main(String[] args) {
        Map <Integer, String> map = new HashMap<>();
        //put can be added and update element
        map.put(1,"Dinosaur");//add
        map.put(2,"Pink Panther");//update
        System.out.println(map);

        String animal = map.get(1);
        System.out.println(animal);
        //Keyset
        Set <Integer> keys = map.keySet();
        System.out.println(keys);

        //containsKey used to check up if the key is exist or not
        if(map.containsKey(1)){
            System.out.println("The key is exist in map program.");
        }
        //use equalIgnoreCase to ignore the different letter between uppercase letter and lowercase letter
        if(map.get(1).equalsIgnoreCase("dinosaur")){
            System.out.println("The value exist in map");
        }
        if(map.isEmpty()){
            System.out.println("There's no data in map.");
        }
        //entryset return the key and the value
        System.out.println(map.entrySet());
        System.out.println(map.size());
        System.out.println(map.values());


    }

}
