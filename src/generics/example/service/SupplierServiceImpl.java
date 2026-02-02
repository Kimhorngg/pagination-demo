package generics.example.service;

import generics.example.model.Supplier;

import java.util.List;

public class SupplierServiceImpl implements CrudService<Long, Supplier> {
    @Override
    public void create(Supplier supplier) {
    }

    @Override
    public void update(Long aLong, Supplier supplier) {

    }

    @Override
    public void delete(Long aLong) {

    }
    @Override
    public List<Supplier> getAll() {
        return List.of();
    }

    @Override
    public Supplier getByID(Long aLong) {
        return null;
    }

    @Override
    public boolean checkIfIDExists(Long aLong) {
        return false;
    }
}
