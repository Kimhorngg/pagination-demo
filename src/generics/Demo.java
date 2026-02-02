package generics;

import java.util.HashMap;
import java.util.Map;

public class Demo {
    public static void main(String[] args) {
        Box <String> box = new Box<>();
        box.setContent("Do you wanna go and grab matcha?");
        System.out.println(box.getContent());

        Box <Integer> box1  = new Box<>();
        box1.setContent(12);
        System.out.println(box1.getContent());

        Box<Float> box2 = new Box<>();
        box2.setContent(3.14F);
        System.out.println(box2.getContent());

        Map<Integer , String> map = new HashMap<>();
        map.put(1,"Hi");
        System.out.println(map.get(1));

        CustomMap <Integer,String> customMap = new CustomMap<>();
        customMap.put(2,"Pink Panther");
        System.out.println(customMap.getValue(2));
        System.out.println("customMap = " + customMap);
      
    }
}
