package ir.maktabsharif.service.Thread;

import ir.maktabsharif.exception.BusinessException;
import ir.maktabsharif.model.Book;
import ir.maktabsharif.service.Impl.BookService;

public class Thread {
    public static BookService bookService = new BookService();

    public static void raceCondition(Book book) {
        book.setAvailableCopies(book.getAvailableCopies() - 1);
        try {
            bookService.update(book);
        }catch (BusinessException e){
            System.out.println("book validation is failed");
        }

    }

    public synchronized void ProducerConsumer() {
        Book book = new Book();

        Object lock = new Object();

        Runnable producer = () -> {
            synchronized (lock) {

                while (book.getTitle() != null) {
                    try {
                        lock.wait();
                    } catch (InterruptedException e) {
                        java.lang.Thread.currentThread().interrupt();
                    }
                }

                book.setTitle("Thread");
                book.setGenre("Thread");
                book.setAuthor("Thread");
                book.setAvailableCopies(20);
                book.setPrice(250.1);

                System.out.println("Producer " + book);

                lock.notifyAll();
            }
        };

        Runnable consumer = () -> {
            synchronized (lock) {

                while (book.getTitle() == null) {
                    try {
                        lock.wait();
                    } catch (InterruptedException e) {
                        java.lang.Thread.currentThread().interrupt();
                    }
                }

                book.setTitle(null);
                book.setGenre(null);
                book.setAuthor(null);
                book.setAvailableCopies(null);
                book.setPrice(null);
                System.out.println();

                System.out.println("Consumer " + book);

                lock.notifyAll();
            }
        };

        java.lang.Thread thread1 = new java.lang.Thread(producer);
        java.lang.Thread thread2 = new java.lang.Thread(consumer);

        thread1.start();
        thread2.start();
    }




}
