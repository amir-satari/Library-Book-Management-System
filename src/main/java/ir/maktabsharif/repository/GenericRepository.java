package ir.maktabsharif.repository;

import ir.maktabsharif.model.BaseModel;


public interface GenericRepository <T extends BaseModel<ID>,ID>{

    Boolean save(T t);

    T findById(ID id);

    T update(T t);

    Boolean delete(ID id);
}
