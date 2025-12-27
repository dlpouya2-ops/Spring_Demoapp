package com.telusko.DemoApp;

import com.telusko.DemoApp.Genres.*;
import jakarta.persistence.*;

@Entity
public class Comic extends LibraryItem{
@Column(nullable = false, length = 20)
@Enumerated(EnumType.STRING)
private Genre genre;

public Comic(String title, String isbn, Genre genre, double price) {
   super(title, isbn, price);
   this.genre=genre;
}

public Comic() {}

@Override
public void display() {
    System.out.println("oh damn so u picked " + getTitle() + " that`s cool men I love this comic too fam");
}
public Genre getGenre() {return genre;}

public void setGenre(Genre genre) {this.genre = genre;}

    @Override
public String toString() {
     return "Comic{" +
            "title='" + getTitle() + '\'' +
            ", isbn='" + getIsbn() + '\'' +
            ", genre='" + genre + '\'' +
            ", price=" + getPrice() +
            '}';
}}