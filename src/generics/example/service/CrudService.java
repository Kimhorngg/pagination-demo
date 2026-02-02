package generics.example.service;

import java.util.List;

public interface CrudService <ID, Entity>{
    void create(Entity entity);
    void update(ID id, Entity entity);
    void delete(ID id);

    List<Entity> getAll();
    Entity getByID (ID id);

    boolean checkIfIDExists (ID id);
}
