package java_collections.map_demo.exercise;

import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Book {
    private static long nextID = 1;
    private Long id;
    private String title;
    private String description;

    public Book(String title, String description){
        this.id= nextID++;
        this.title = title;
        this.description= description;
    }
}
