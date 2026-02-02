package java_collections;

import java.util.ArrayList;
import java.util.List;

public class CrudDemo {
    public static void main(String[] args) {
        //Create, Read, Update, Delete
        List <Integer> data = List.of(3,2,4,5,1);
        List <Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.addAll(data);
        numbers.add(3,9);
        System.out.println(numbers);

        System.out.println("First element: "+ numbers.getFirst());
        System.out.println("Last element: "+ numbers.getLast());
        System.out.println("Index: "+numbers.get(numbers.size()-2));
        System.out.println(numbers);
        numbers.set(numbers.size()-1,20);
        System.out.println("Update element:"+ numbers);

        numbers.remove(Integer.valueOf(1));
        numbers.remove(1);
        System.out.println(numbers);
        numbers.removeIf(e -> e < 5);
        System.out.println(numbers);


        numbers.forEach(e -> System.out.println(e));
        numbers.forEach(System.out::println);
        for(Integer e: numbers){
            System.out.println(e);
        }
    }
}
