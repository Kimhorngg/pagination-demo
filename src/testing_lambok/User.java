package testing_lambok;

import lombok.*;
@Setter
@Getter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class User {
    private String password,name,email;
    private Integer id;

}
