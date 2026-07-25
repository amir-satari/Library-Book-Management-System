package ir.maktabsharif.repository;

import ir.maktabsharif.model.BaseModel;


public interface GenericRepository <T extends BaseModel<ID>,ID>{

    void save(T t);

    T findById(ID id);

    T update(T t);

    void delete(ID id);
}
