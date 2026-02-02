package java_collections.exercise;

import lombok.*;

@Setter
@Getter
@ToString
@NoArgsConstructor
@AllArgsConstructor

public class Product {
    private static int nextId = 1;
    private Integer id;
    private String name;
    private Double price;

    public Product(String name, Double price){
        this.id = nextId++;
        this.name = name;
        this.price = price;
    }


}
