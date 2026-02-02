package oopbasic.encapsulation;

public class Main {

    public static void main(String[] args) {

        Product product = new Product();
        product.setName("Pepsi");
        System.out.println("Product name: "+product.getName());
        product.setId(1);
        System.out.println("Product id: "+product.getID());
        product.setPrice(1.2);
        System.out.println("Product price: "+product.getPrice() +"$");
    }
}
