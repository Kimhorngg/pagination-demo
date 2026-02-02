package generics;

import java.util.List;

public class GenericMethod {
    //upper bounded accept the datatype from the child of a class ex: number (int, double,float...)
    public <T extends Number > void prinArr(List<T> list){
        for(T str : list){
            System.out.println(str);
        }
    }
    //using upper bounded type
     public void printArrNumbers(List <? extends Number> numbers){
        numbers.forEach(System.out::println);
    }
    public Double Sum(List<? extends Number>numbers){
        double sum = 0;
        for(Number e: numbers ){
            sum+= e.doubleValue();
        }
        System.out.println("Sum :"+sum);
       return sum;
    }
    //lower bound accept the parent type of it and its own datatype ex: Number or Integer
    public void printNums(List<? super Integer> numbers){
        numbers.forEach(System.out::println);
    }

    public static void main(String[] args) {
        List<String> names = List.of("Tony","Luffy","Chopper");
        List<Integer> numbers = List.of(1,2,3,4,5,6);
        List<Float> numbers2 = List.of(1F,2F,3F,4F,5F,6F);
        List<Long> numbers3 = List.of(1L,2L,3L,4L,5L,6L);
        List<Short> numbers4 = List.of((short)4,(short) 5);
        List<Double> numbers5 = List.of(1.0,2.0,3.0);

        GenericMethod genericMethod = new GenericMethod();
        genericMethod.prinArr(numbers);
        genericMethod.prinArr(numbers2);
        genericMethod.prinArr(numbers3);
        genericMethod.prinArr(numbers4);
        genericMethod.prinArr(numbers5);

        System.out.println("Sum of Double:"+  genericMethod.Sum(numbers5));
        System.out.println("Sum of Integer:"+  genericMethod.Sum(numbers));
        System.out.println("Sum of Float:"+  genericMethod.Sum(numbers2));
        System.out.println("Sum of Short:"+  genericMethod.Sum(numbers4));
        System.out.println("Sum of Long:"+  genericMethod.Sum(numbers3));

        List<Number> numberList = List.of(
                2,3.5,9
        );
        genericMethod.printNums(numberList);




    }
}
