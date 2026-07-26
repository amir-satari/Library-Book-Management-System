package ir.maktabsharif.repository.Impl;

import ir.maktabsharif.exception.BookNotFoundException;
import ir.maktabsharif.exception.JpaOperatorException;
import ir.maktabsharif.model.Book;
import ir.maktabsharif.repository.interfaces.BookGenericRepository;
import ir.maktabsharif.util.JPAConnection;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.TypedQuery;

import java.util.List;

public class BookRepository implements BookGenericRepository {
    @Override
    public void save(Book book) {
        EntityManager em = JPAConnection.createEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            em.persist(book);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()){
                tx.rollback();
            }
            throw new JpaOperatorException("The book was not added");
        }finally {
            em.close();
        }
    }

    @Override
    public Book findById(Integer integer) {
        EntityManager em = JPAConnection.createEntityManager();
        Book book =  em.find(Book.class,integer);
        if (book != null) return book;
        throw new BookNotFoundException("Book not found");

    }

    @Override
    public Book update(Book book) {
        EntityManager em = JPAConnection.createEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();

            Book book1 = em.find(Book.class,book.getId());

            book1.setTitle(book.getTitle());
            book1.setAuthor(book.getAuthor());
            book1.setGenre(book.getGenre());
            book1.setPrice(book.getPrice());
            book1.setAvailableCopies(book.getAvailableCopies());


            tx.commit();
            return book;
        } catch (Exception e) {
            if (tx.isActive()){
                tx.rollback();
            }
            throw new BookNotFoundException("The book was not updated");
        }finally {
            em.close();
        }
    }

    @Override
    public void delete(Integer integer) {
        EntityManager em = JPAConnection.createEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            em.remove(em.find(Book.class,integer));
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()){
                tx.rollback();
            }
            throw new BookNotFoundException("Book not found exception for delete");
        }

    }

    @Override
    public List<Book> findAll() {
        EntityManager em = JPAConnection.createEntityManager();

        try {
            String query = "SELECT b FROM Book b";

            TypedQuery<Book> books =  em.createQuery(query,Book.class);

            return books.getResultList();
        }finally {
            em.close();
        }
    }
}
