package br.com.projeto.library.system.model;

import java.math.BigDecimal;

import br.com.projeto.library.system.enums.PublicationGenre;

public class Book extends Publication{

    private BigDecimal rentalDayPrice;

    public Book(String title, String author, int year, PublicationGenre genre) {
        super(title, author, year, genre);
    }

    public BigDecimal getRentalPrice() {
        return rentalDayPrice;
    }

    public void setRentalPrice(BigDecimal rentalDayPrice) {
        this.rentalDayPrice = rentalDayPrice;
    }

    @Override
    public String getType() {
        return "Book";
    }

    @Override
    public BigDecimal calculateFine(int overdueDays) {
        return rentalDayPrice.multiply(new BigDecimal(0.1).multiply(new BigDecimal(overdueDays)));
    }

}
