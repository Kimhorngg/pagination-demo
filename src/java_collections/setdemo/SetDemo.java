package java_collections.setdemo;

import java.util.*;

public class SetDemo {
    public static void main(String[] args) {
        Set <Integer> set = new HashSet<>();
//        for num it'll automatically sort
        set.add(1);
        set.add(2);
        set.add(3);
        set.add(4);
        set.add(10);
        set.add(5);
        System.out.println(set);

        Set< String > names = new HashSet<>();
//        for string hashset doesn't sort the data it'll show it randomly
        names.add("Zhang lurang");
        names.add("Edward Martin");
        names.add("Sangyan");
        System.out.println(names);

        Set< String > fruit = new TreeSet<>();
//        for string treeset sort the data depends on the first letter A->Z
        fruit.add("Apple");
        fruit.add("Strawberry");
        fruit.add("Pineapple");
        fruit.add("Orange");
        System.out.println(fruit);

        List<String> nameList = new ArrayList<>(){{
            add("Lin yi");
            add("Gu WeiYi");
            add("Jang Uk");
            add("Jang Uk");
            add("Lip");
        }};

        System.out.println(nameList);
        Set <String> anotherNamelist = new HashSet<>(nameList);
        System.out.println(anotherNamelist);
    }
}
