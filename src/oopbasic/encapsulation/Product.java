package oopbasic.encapsulation;

public class Product {
    private int id;
    private String name;
    double price;

    Product() {
    }

    Product( int id, String name, double price){
        this.id = id;
        this.name = name;
        this.price = price;
    }
   public void setName(String name){
       this.name = name;
   }
    public String getName() {
        return name;
    }
    public void setId(int id){
        this.id= id;
    }
    public int getID(){
        return id;
    }
    public void setPrice(double price){
        this.price = price;
    }
    public double getPrice(){
        return price;
    }

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                '}';
    }
}
