package generics.example.service;

import generics.example.model.Category;

import java.util.List;

public class CategoryServiceImpl implements CrudService <Long, Category>{
    @Override
    public void create(Category category) {
    }

    @Override
    public void update(Long aLong, Category category) {
    }

    @Override
    public void delete(Long aLong) {
    }

    @Override
    public List<Category> getAll() {
        return List.of();
    }

    @Override
    public Category getByID(Long aLong) {
        return null;
    }

    @Override
    public boolean checkIfIDExists(Long aLong) {
        return false;
    }
}
