package java_collections.setdemo;

import java.util.*;

public class CardExample {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<String> value = List.of(
          "2","3","4","5","6","7","8","9","10","J","K","Q","A"
        );
        List<String >face = List.of(
                "♠\uFE0F","♣\uFE0F","♥\uFE0F","♦\uFE0F"
        );
        Set <String> cards = new HashSet <> ();
        for(String v : value){
            for(String f : face){
                cards.add(v+f);
            }
        }
        System.out.println(cards);
        System.out.print("Input the number of people who plays the card: ");
        int amountOfPeople = scanner.nextInt();
        List <String> card2 = new ArrayList<>(cards);
        Collections.shuffle(card2);
        for(int i = 0; i <amountOfPeople; i++) {
            List <String> cardForEach = new ArrayList<>();
            while(cardForEach.size() < 3){
              String element = card2.removeLast();
              cardForEach.add(element);
            }
            System.out.printf("Player %d: %s\n",(i+1),cardForEach);
        }


    }
}
