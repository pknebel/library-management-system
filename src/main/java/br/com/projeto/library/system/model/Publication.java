package br.com.projeto.library.system.model;

import java.math.BigDecimal;

import br.com.projeto.library.system.enums.PublicationGenre;

public abstract class Publication {

    private Long publicationId;
    private String title;
    private String author;
    private int year;
    private PublicationGenre genre;

    public Publication(String title, String author, int year, PublicationGenre genre){
        this.title = title;
        this.author = author;
        this. year = year;
        this.genre = genre;

    }

    public abstract String getType();

    public abstract BigDecimal calculateFine(int overdueDays);

    public Long getId() {
        return publicationId;
    }

    public void setId(Long publicationId) {
        this.publicationId = publicationId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public PublicationGenre getGenre() {
        return genre;
    }

    public void setGenre(PublicationGenre genre) {
        this.genre = genre;
    }

}
