package com.telusko.DemoApp;

import jakarta.persistence.*;

@MappedSuperclass
public abstract class LibraryItem {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
private String title;
@Column(nullable = false, unique = true)
private String isbn;
private double price;

public LibraryItem(String title, String isbn, double price) {
    this.title=title;
    this.isbn=isbn;
    this.price=price;
}

public LibraryItem() {}
public String getTitle() {return title;}
public Long getId() {return id;}
public String  getIsbn() {return isbn;}
public double getPrice() {return price;}
public void setPrice(double newprice) {this.price=newprice;}
public abstract void display();

}