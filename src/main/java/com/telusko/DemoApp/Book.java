package com.telusko.DemoApp;

import com.telusko.DemoApp.Genres.Genre;
import jakarta.persistence.*;

@Entity
public class Book extends LibraryItem implements Borrowable{
@Column(nullable = false, length = 20)
@Enumerated(EnumType.STRING)
private Genre genre;
@Column(nullable = false)
private String author;
private int publicationYear;
private int numberOfPages;

public Book(String title, String isbn, Genre genre, String author, int publicationYear, int numberOfPages, double price){
    super(title, isbn, price);
    this.genre = genre;
    this.author = author;
    this.publicationYear = publicationYear;
    this.numberOfPages = numberOfPages;
}

public Book() {}

@Override
public void display() {
    System.out.println("ay men why u tripping u just picked " + getTitle() + " wait a damn minute u read book?");
}

public Genre getGenre() {return genre;}
public String getAuthor() {return author;}
public int getPublicationYear() {return publicationYear;}
public int getNumberOfPages() {return numberOfPages;}
public String getDescription() {return getTitle() + " General Book bro";}

@Override
public String toString() {
    return "Book{" +
           "title='" + getTitle() + '\'' +
           ", isbn='" + getIsbn() + '\'' +
           ", genre='" + genre + '\'' +
           ", author='" + author + '\'' +
           ", publicationYear=" + publicationYear +
           ", numberOfPages=" + numberOfPages +
           ", price=" + getPrice() +
           '}';
}

@Override
public void borrow() {System.out.println("yeah men u can borrow " + getTitle());}
@Override
public void giveback() {System.out.println("thx blud " + getTitle() + " is clean");}

}