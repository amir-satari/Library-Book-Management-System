package ir.maktabsharif.service.Impl;

import ir.maktabsharif.exception.BookNotFoundException;
import ir.maktabsharif.exception.BusinessException;
import ir.maktabsharif.exception.JpaOperatorException;
import ir.maktabsharif.model.Book;
import ir.maktabsharif.repository.Impl.BookRepository;
import ir.maktabsharif.service.GenericService;

public class BookService implements GenericService<Book,Integer> {

    BookRepository bookRepository;

    public BookService(){
        bookRepository = new BookRepository();
    }

    private void validation(Book book){
        if (book.getTitle().isBlank())throw new BusinessException("Book title is empty");
        if (book.getAuthor().isBlank())throw new BusinessException("Book Author is empty");
        if (book.getPrice() < 0)throw new BusinessException("Book price is negative");
        if (book.getAvailableCopies() < 0)throw new BusinessException("Book Available Copies is negative");
    }

    @Override
    public void save(Book book) {
        try {
            validation(book);
            bookRepository.save(book);
        }catch (BusinessException | JpaOperatorException e){
            throw new  BusinessException("Book doesn't added successfully");
        }
    }

    @Override
    public Book findById(Integer integer) {
        try {
            return bookRepository.findById(integer);
        }catch (BookNotFoundException e){
            throw new BusinessException("Book not found!");
        }
    }

    @Override
    public Book update(Book book) {
        try {
            validation(book);
            return bookRepository.update(book);
        } catch (BookNotFoundException | BusinessException e) {
            throw new BusinessException("Book not updated");
        }
    }

    @Override
    public void delete(Integer integer) {

        try {
            bookRepository.delete(integer);
        } catch (BookNotFoundException e) {
            throw new BusinessException("Book delete operation failed!");
        }


    }
}
