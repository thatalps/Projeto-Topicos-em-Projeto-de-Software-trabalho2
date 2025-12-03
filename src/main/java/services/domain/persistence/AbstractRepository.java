package services.domain.persistence;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.function.Function;

public abstract class AbstractRepository<T extends Entity, D extends EntityDTO> implements IRepository<T> {

    private final IDAO<D> dao;
    private final Function<T, D> toDTOConverter;
    private final Function<D, T> fromDTOConverter;

    protected AbstractRepository(IDAO<D> dao,
                                 Function<T, D> toDTOConverter,
                                 Function<D, T> fromDTOConverter) {
        this.dao = dao;
        this.toDTOConverter = toDTOConverter;
        this.fromDTOConverter = fromDTOConverter;
    }

    @Override
    public void add(T entity) {
        if (entity.getId() == null) {
            entity.setId(UUID.randomUUID());
            dao.insert(toDTOConverter.apply(entity));
        } else {
            dao.update(toDTOConverter.apply(entity));
        }
    }

    @Override
    public void remove(T entity) {
        if (entity.getId() != null) {
            dao.delete(toDTOConverter.apply(entity));
            entity.setId(null);
        }
    }

    @Override
    public List<T> findAll() {
        List<T> entities = new ArrayList<>();
        for (var dto : dao.findAll()) {
            entities.add(fromDTOConverter.apply(dto));
        }
        return entities;
    }

    protected IDAO<D> getDAO() {
        return dao;
    }

    protected D convertToDTO(T entity) {
        return toDTOConverter.apply(entity);
    }

    protected T convertFromDTO(D dto) {
        return fromDTOConverter.apply(dto);
    }
}