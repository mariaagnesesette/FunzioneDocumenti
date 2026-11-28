package com.test.entities;

import java.math.BigDecimal;

public class Order {
    
    private static int counter = 0;
    private int id;
    private BigDecimal amount;  //uso BigDecimal sia perchè non mi tronca il decimale
                                //sia perchè posso confrontarlo con un valore nullo
                                //mi accetta anche i valori scritti sotto Stringa
                                //a differenza del Double che ha dei limiti
    private Status status;


    public Order(BigDecimal amount, Status status) {
        counter ++;
        this.id = counter;
        this.amount = amount;
        this.status = status;
    }


    public int getId() {
        return id;
    }


    public BigDecimal getAmount() {
        return amount;
    }


    public Status getStatus() {
        return status;
    }


    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }


    public void setStatus(Status status) {
        this.status = status;
    }

}
