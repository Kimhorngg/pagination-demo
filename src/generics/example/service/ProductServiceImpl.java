package generics.example.service;

import java_collections.exercise.Product;
import java_collections.exercise.ProductService;

import java.util.List;

public class ProductServiceImpl implements ProductService {

    @Override
    public void createProduct(Product product) {

    }

    @Override
    public void updateProductByID(Integer id, Product product) {

    }

    @Override
    public void deleteProductByID(Integer id) {

    }

    @Override
    public List<Product> getAllProducts() {
        return List.of();
    }

    @Override
    public Product getProductById(Integer id) {
        return null;
    }

    @Override
    public boolean checkIfProductExists(Integer id) {
        return false;
    }
}
