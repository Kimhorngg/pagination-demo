package testing_lambok;

import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.Table;

public class Main {
    public static void main(String[] args) {
        User user = new User();
        user.setId(1);
        user.setName("Zhang lurang");
        System.out.println("Username: "+user.getName());

        User user1 = new User("123456","koko","jfsljfl@gmail.com",1);
        System.out.println(user1);

        //4 for columns
        Table table = new Table(4, BorderStyle.UNICODE_BOX_DOUBLE_BORDER);

        table.addCell("    ID   ");
        table.addCell("    Name    ");
        table.addCell("    Email    ");
        table.addCell("    Password    ");
        table.addCell("    "+user.getId().toString());
        table.addCell(user.getName());
        table.addCell(user.getEmail());
        table.addCell(user.getPassword());
        System.out.println(table.render());

    }
}
