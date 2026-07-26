package ir.maktabsharif.service;

import ir.maktabsharif.repository.Impl.BookRepository;
import ir.maktabsharif.repository.Impl.MemberRepository;

import java.util.OptionalDouble;

public class Reports {
    BookRepository bookRepository;
    MemberRepository memberRepository;

    public Reports(){
        bookRepository = new BookRepository();
        memberRepository = new MemberRepository();
    }


    public void totalNumberOfBooks(){
        Long a = bookRepository.findAll().stream().count();
        System.out.println("Total number of books "+a);
    }

    public void averageBookPrice(){
        OptionalDouble a = bookRepository.findAll().stream().mapToDouble(b -> b.getPrice()).average();
        System.out.println("Average book price"+a);
    }

    public void mostExpensiveBook(){
        OptionalDouble a = bookRepository.findAll().stream().mapToDouble(b -> b.getPrice()).max();
        System.out.println("Most expensive book "+a);
    }
}
