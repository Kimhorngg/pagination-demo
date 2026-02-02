package java_collections.exercise;

import java.util.List;

public interface ProductService {
    void createProduct(Product product);
    void updateProductByID(Integer id, Product product);
    void deleteProductByID(Integer id);
    List<Product> getAllProducts();
    Product getProductById(Integer id);
    boolean checkIfProductExists(Integer id);

}
