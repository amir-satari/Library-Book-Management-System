package ir.maktabsharif.repository.interfaces;

import ir.maktabsharif.model.Book;
import ir.maktabsharif.repository.GenericRepository;

import java.util.List;

public interface BookGenericRepository extends GenericRepository<Book,Integer> {

    List<Book> findAll();
}
