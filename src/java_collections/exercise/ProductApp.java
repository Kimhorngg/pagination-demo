package java_collections.exercise;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.Table;

public class ProductApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ProductService productService = new ProductServiceImplement();

        String menu = """
                ===== [[ Product Management ]] =====
                         1. Create Product
                         2. Update Product
                         3. Delete Product
                         4. Get All Products
                         5. Get product by ID
                         0. Exit
                """;

        while (true) {
            System.out.println(menu);
            int option;
            do {
                try {
                    System.out.print("Enter an option: ");
                    option = Integer.parseInt(scanner.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("Error: " + e.getMessage());
                    option = -1;
                }
            } while (option < 0 || option > 5);

            if (option == 0) System.exit(0);

            switch (option) {
                case 1 -> {
                    System.out.println("=== [[ Create Product ]] ===");
                    System.out.print("[+] Input Name: ");
                    String name = scanner.nextLine();

                    System.out.print("[+] Input Price: ");
                    Double price = Double.parseDouble(scanner.nextLine());

                    // Create new product object
                    Product newProduct = new Product(name, price);
                    // add new product object to ArrayList
                    productService.createProduct(newProduct);
                }
                case 2 -> {
                    System.out.println("=== [[ Update Product ]] ===");
                    int id;
                    do{
                        System.out.print("Enter id to update: ");
                       id = Integer.parseInt(scanner.nextLine());
                    }while(!productService.checkIfProductExists(id));


                    Product existsProduct = productService.getProductById(id);
                    existsProduct.setId(id);
                    System.out.print("Enter new name: ");
                    existsProduct.setName(scanner.nextLine());
                    System.out.print("Enter new price: ");
                    existsProduct.setPrice(Double.parseDouble(scanner.nextLine()));

                    productService.updateProductByID(id, existsProduct);
                }
                case 3 -> {
                    System.out.println("=== [[ Delete Product ]] ===");
                    System.out.print("Enter id to delete: ");
                    int id = Integer.parseInt(scanner.nextLine());

                    productService.deleteProductByID(id);

                }
                case 4 -> {
                    List<Product> products = productService.getAllProducts();
                    Table table = new Table(3,BorderStyle.UNICODE_BOX_DOUBLE_BORDER);
                    table.addCell(" ID ");
                    table.addCell(" Name ");
                    table.addCell(" Price ");
                    for(Product pro : products){
                        table.addCell(pro.getId().toString());
                        table.addCell(pro.getName());
                        table.addCell(pro.getPrice().toString());
                    }
                    System.out.println(table.render());

                }
                case 5 -> {
                    System.out.println("=== [[ Product Detail ]] ===");
                    System.out.print("Enter id to get: ");
                    int id = Integer.parseInt(scanner.nextLine());
                    Product product = productService.getProductById(id);

                    System.out.println(product);

                }
                default -> System.out.println("[!] Invalid option!");
            }

        }

    }
}
