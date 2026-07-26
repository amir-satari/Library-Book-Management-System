package ir.maktabsharif;

import ir.maktabsharif.exception.BookNotFoundException;
import ir.maktabsharif.exception.BusinessException;
import ir.maktabsharif.model.Book;
import ir.maktabsharif.service.Impl.BookService;
import ir.maktabsharif.service.Impl.MemberService;
import ir.maktabsharif.service.Reports;

import java.util.Scanner;

public class Main {
    public static Scanner scanner = new Scanner(System.in);
    public static BookService bookService = new BookService();
    public static MemberService memberService = new MemberService();
    public static Reports reports = new Reports();
    public static void main(String[] args) {

        while (true){
            System.out.println("========== Library Book Management System ==========\n" +
                    "1. Add Book\n" +
                    "2. Update Book\n" +
                    "3. Delete Book\n" +
                    "4. Add Member\n" +
                    "5. Update Member\n" +
                    "6. Delete Member\n" +
                    "7. Reports\n" +
                    "8. Thread Exercises\n" +
                    "9. Exit\n" +
                    "enter : ");
            int menu = scanner.nextInt();

            switch (menu){
                case 1:
                    AddBook();
                    break;

                case 2:
                    UpdateBook();
                    break;
                case 3:
                    DeleteBook();
                    break;

            }

        }
    }

    public static void AddBook(){
        System.out.println("enter title : ");
        String title = scanner.next();

        System.out.println("enter genre : ");
        String genre = scanner.next();

        System.out.println("enter author : ");
        String author = scanner.next();

        System.out.println("enter availableCopies : ");
        Integer availableCopies = scanner.nextInt();

        System.out.println("enter price : ");
        Double price = scanner.nextDouble();

        Book book = new Book(title,genre,author,availableCopies,price);
        try {
            bookService.save(book);
            System.out.println("Book add successfully "+book);
        }catch (BusinessException e){
            System.out.println("The addition operation encountered an error.");
        }
    }

    public static void UpdateBook(){
        System.out.println("enter id : ");
        Integer id = scanner.nextInt();

        try {
            bookService.findById(id);

            System.out.println("enter title : ");
            String title = scanner.next();

            System.out.println("enter genre : ");
            String genre = scanner.next();

            System.out.println("enter author : ");
            String author = scanner.next();

            System.out.println("enter availableCopies : ");
            Integer availableCopies = scanner.nextInt();

            System.out.println("enter price : ");
            Double price = scanner.nextDouble();

            Book book = new Book(title,genre,author,availableCopies,price);
            book.setId(id);

            bookService.update(book);

            System.out.println("Update successfully "+book);

        }catch (BusinessException e){
            System.out.println("ID Not Found ");
        }



    }

    public static void DeleteBook(){
        System.out.println("enter id : ");
        Integer id = scanner.nextInt();

        try {
            bookService.delete(id);
            System.out.println("Book deleted");
        }catch (BusinessException e){
            System.out.println("Book Id not found!");
        }
    }

}
