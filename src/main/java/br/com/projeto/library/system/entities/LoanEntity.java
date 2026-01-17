package br.com.projeto.library.system.entities;

import java.math.BigDecimal;
import java.time.LocalDate;

import br.com.projeto.library.system.enums.LoanStatus;
import br.com.projeto.library.system.model.Publication;
import br.com.projeto.library.system.model.User;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class LoanEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long loanId;
    
    private User user;
    private Publication publication;
    private LocalDate loanDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private BigDecimal fineAmount;
    private LoanStatus status;


}
