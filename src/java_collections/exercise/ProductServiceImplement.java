package java_collections.exercise;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ProductServiceImplement implements ProductService{

    List<Product> productList = new ArrayList<>(){{
        add(new Product("Coca", 1.5));
        add(new Product("Pepsi", 1.2));
        add(new Product("Soju", 1.8));
        add(new Product("Sting", 1.1));
    }};
    @Override
    public void createProduct(Product product) {
       productList.add(product);
    }

    @Override
    public void updateProductByID(Integer id, Product product) {
       for(int i = 0; i < productList.size(); i++){
           if(productList.get(i).getId().equals(id)){
               productList.set(i,product);
               break;
           }
       }
    }

    @Override
    public void deleteProductByID(Integer id) {
        for(int i = 0; i < productList.size(); i++){
            if(productList.get(i).getId().equals(id)){
                productList.remove(i);
                break;
            }
        }
    }

    @Override
    public List<Product> getAllProducts() {
        return productList;
    }

    @Override
    public Product getProductById(Integer id) {
        for(int i = 0; i < productList.size(); i++){
            if(productList.get(i).getId().equals(id)){
                return productList.get(i);
            }
        }
        return null;
    }

    @Override
    public boolean checkIfProductExists(Integer id) {
        for(Product pro : productList){
            if(pro.getId().equals(id)){
                return true;
            }
        }
        System.out.println("[!] Product doesn't exist.");
        return false;
    }
}
