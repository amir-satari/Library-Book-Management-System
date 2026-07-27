package ir.maktabsharif;

import ir.maktabsharif.exception.BusinessException;
import ir.maktabsharif.model.Book;
import ir.maktabsharif.model.Member;
import ir.maktabsharif.service.Impl.BookService;
import ir.maktabsharif.service.Impl.MemberService;
import ir.maktabsharif.service.Reports;

import java.util.Scanner;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    public static Scanner scanner = new Scanner(System.in);
    public static BookService bookService = new BookService();
    public static MemberService memberService = new MemberService();
    public static Reports reports = new Reports();
    public static ir.maktabsharif.service.Thread.Thread thread = new ir.maktabsharif.service.Thread.Thread();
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
                case 4:
                    AddMember();
                    break;
                case 5:
                    UpdateMember();
                    break;
                case 6:
                    DeleteMember();
                    break;
                case 7:
                    Reports();
                case 8:
                    ThreadExercises();
                    break;
                case 9:
                    return;
                default:
                    System.out.println("number is failed");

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


    public static void AddMember(){
        System.out.println("enter full name : ");
        String phoneNumber = scanner.next();

        System.out.println("enter phone Number : ");
        String fullName = scanner.next();
        Member member = new Member(fullName,phoneNumber);

        try {
            memberService.save(member);
            System.out.println("Member added successfully "+member);
        }catch (BusinessException e){
            System.out.println("The addition operation encountered an error.");
        }


    }
    public static void UpdateMember(){
        System.out.println("enter id : ");
        Integer id = scanner.nextInt();

        try {
            memberService.findById(id);

            System.out.println("enter full name : ");
            String phoneNumber = scanner.next();

            System.out.println("enter phone Number : ");
            String fullName = scanner.next();

            Member member = new Member(fullName,phoneNumber);
            member.setId(id);

            memberService.update(member);
            System.out.println("Update successfully "+member);

        }catch (BusinessException e){
            System.out.println("ID Not Found ");
        }

    }
    public static void DeleteMember(){
        System.out.println("enter id : ");
        Integer id = scanner.nextInt();

        try {
            memberService.delete(id);
            System.out.println("Member deleted");
        }catch (BusinessException e){
            System.out.println("Member Id not found!");
        }

    }

    public static void Reports(){
        reports.averageBookPrice();
        reports.mostExpensiveBook();
        reports.totalNumberOfBooks();
    }



    public static void ThreadExercises(){
        System.out.println("a. Race Condition\n" +
                "b. Producer–Consumer\n" +
                "c. ExecutorService \n" +
                "enter : ");
        String menu = scanner.next();

        switch (menu){
            case "a":
                RaceCondition();
                break;
            case "b":
                ProducerConsumer();
                break;
            case "c":
                ExecutorService();
                break;
        }



    }

    public static void RaceCondition()  {
        System.out.println("enter id : ");
        Integer id = scanner.nextInt();

        Book book = bookService.findById(id);
        System.out.println("Before race Condition");
        System.out.println("Book to race Condition "+book);

        System.out.println();



        Runnable runnable1 = () -> {
            System.out.println();
            System.out.println(Thread.currentThread()+" is working to booked a book ...");
            ir.maktabsharif.service.Thread.Thread.raceCondition(book);
        };

        Runnable runnable2 = () -> {
            System.out.println();
            System.out.println(Thread.currentThread()+" is working to booked a book ...");
            ir.maktabsharif.service.Thread.Thread.raceCondition(book);
        };

        Thread thread1 = new Thread(runnable1);
        Thread thread2 = new Thread(runnable2);


        thread2.start();
        thread1.start();


        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            System.out.println("thread failed!");
        }


        System.out.println("After race Condition Book now "+bookService.findById(id));


    }
    public static void ProducerConsumer(){
        for (int i = 0; i < 10; i++) {
            thread.ProducerConsumer();
        }
    }
    public static void  ExecutorService(){
        ExecutorService executorService = Executors.newFixedThreadPool(5);

        Runnable task1 = () -> {
            System.out.println(Thread.currentThread().getName() + " Start task 1 ...");
            System.out.println("task 1");
            System.out.println(Thread.currentThread().getName() + " end task 1 ...");
        };
        Runnable task2 = () -> {
            System.out.println(Thread.currentThread().getName() + " Start task 2 ...");
            System.out.println("task 2");
            System.out.println(Thread.currentThread().getName() + " end task 2 ...");
        };
        Runnable task3 = () -> {
            System.out.println(Thread.currentThread().getName() + " Start task 3 ...");
            System.out.println("task 3");
            System.out.println(Thread.currentThread().getName() + " end task 3 ...");
        };
        Runnable task4 = () -> {
            System.out.println(Thread.currentThread().getName() + " Start task 4 ...");
            System.out.println("task 4");
            System.out.println(Thread.currentThread().getName() + " end task 4 ...");
        };
        Runnable task5 = () -> {
            System.out.println(Thread.currentThread().getName() + " Start task 5 ...");
            System.out.println("task 5");
            System.out.println(Thread.currentThread().getName() + " end task 5 ...");
        };
        Runnable task6 = () -> {
            System.out.println(Thread.currentThread().getName() + " Start task 6 ...");
            System.out.println("task 6");
            System.out.println(Thread.currentThread().getName() + " end task 6 ...");
        };
        Runnable task7 = () -> {
            System.out.println(Thread.currentThread().getName() + " Start task 7 ...");
            System.out.println("task 7");
            System.out.println(Thread.currentThread().getName() + " end task 7 ...");
        };
        Runnable task8 = () -> {
            System.out.println(Thread.currentThread().getName() + " Start task 8 ...");
            System.out.println("task 8");
            System.out.println(Thread.currentThread().getName() + " end task 8 ...");
        };
        Runnable task9 = () -> {
            System.out.println(Thread.currentThread().getName() + " Start task 9 ...");
            System.out.println("task 9");
            System.out.println(Thread.currentThread().getName() + " end task 9 ...");
        };
        Runnable task10 = () -> {
            System.out.println(Thread.currentThread().getName() + " Start task 10 ...");
            System.out.println("task 10");
            System.out.println(Thread.currentThread().getName() + " end task 10 ...");
        };

        executorService.execute(task1);
        executorService.execute(task2);
        executorService.execute(task3);
        executorService.execute(task4);
        executorService.execute(task5);
        executorService.execute(task6);
        executorService.execute(task7);
        executorService.execute(task8);
        executorService.execute(task9);
        executorService.execute(task10);

        executorService.shutdown();


    }


}
