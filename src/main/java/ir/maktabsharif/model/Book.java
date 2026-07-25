package ir.maktabsharif.model;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.util.Objects;

@Entity
public class Book extends BaseModel<Integer>{

    @Column(nullable = false,length = 25)
    private String title;
    @Column(nullable = false,length = 50)
    private String genre;
    private String author;
    private Integer availableCopies;
    private Double price;

    public Book(String title, String genre, String author, Integer availableCopies, Double price) {
        this.title = title;
        this.genre = genre;
        this.author = author;
        this.availableCopies = availableCopies;
        this.price = price;
    }


    public Book() {

    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public Integer getAvailableCopies() {
        return availableCopies;
    }

    public void setAvailableCopies(Integer availableCopies) {
        this.availableCopies = availableCopies;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return Objects.equals(title, book.title);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(title);
    }

    @Override
    public String toString() {
        return "Book{" +
                "title='" + title + '\'' +
                ", genre='" + genre + '\'' +
                ", author='" + author + '\'' +
                ", availableCopies=" + availableCopies +
                ", price=" + price +
                '}';
    }
}
