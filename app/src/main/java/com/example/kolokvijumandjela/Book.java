package com.example.kolokvijumandjela;

public class Book {
    private String naziv;
    private String autor;

    public Book(String naziv, String autor) {
        this.naziv = naziv;
        this.autor = autor;
    }

    public String getNaziv() { return naziv; }
    public String getAutor() { return autor; }
}