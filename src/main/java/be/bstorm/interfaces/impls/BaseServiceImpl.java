package be.bstorm.interfaces.impls;

import be.bstorm.models.BaseEntity;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Timer;

public class BaseServiceImpl<TEntity extends BaseEntity<TId>,TId> {

    private List<TEntity> entities = new ArrayList<TEntity>();

    public List<TEntity> getAll() {

        return entities;
    }

    public Optional<TEntity> getById(TId id) {
        return entities
                .stream()
                .filter(u -> u.getId() == id)
                .findFirst();
    }

    public void add(TEntity entity) {
        entities.add(entity);
    }

//    public abstract void update(TId id, TEntity entity);

    public void deleteUser(TId id) {

        TEntity existing = getById(id).orElseThrow();

        entities.remove(existing);
    }
}
