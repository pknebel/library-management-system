package br.com.projeto.library.system.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import br.com.projeto.library.system.enums.LoanStatus;

public class Loan {

    private Long loanId;
    private User user;
    private Publication publication;
    private LocalDate loanDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private BigDecimal fineAmount;
    private LoanStatus status;

    public Loan(User user, Publication publication, int loanPeriodDays){
        this.user = user;
        this.publication = publication;
        this.loanDate = LocalDate.now();
        this.dueDate = loanDate.plusDays(loanPeriodDays);

    }

    public void returnPublication(){
        this.returnDate = LocalDate.now();
        calculateFine();
    }

    private void calculateFine(){
        if(returnDate.isAfter(dueDate)){
            long overdueDays = ChronoUnit.DAYS.between(dueDate, returnDate);
            this.fineAmount = publication.calculateFine((int) overdueDays);
        }
    }

    public Long getLoanId() {
        return loanId;
    }

    public void setLoanId(Long loanId) {
        this.loanId = loanId;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Publication getPublication() {
        return publication;
    }

    public void setPublication(Publication publication) {
        this.publication = publication;
    }

    public LocalDate getLoanDate() {
        return loanDate;
    }

    public void setLoanDate(LocalDate loanDate) {
        this.loanDate = loanDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public BigDecimal getFineAmount() {
        return fineAmount;
    }

    public void setFineAmount(BigDecimal fineAmount) {
        this.fineAmount = fineAmount;
    }

    public LoanStatus getStatus() {
        return status;
    }

    public void setStatus(LoanStatus status) {
        this.status = status;
    }

}
