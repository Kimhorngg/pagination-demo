package generics.example.service;

import generics.example.model.Product;

public interface ProductService extends CrudService<Long, Product>{
    void extraMethod();
    void extraMethod2();
    void extraMethod3();

}
