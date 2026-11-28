package com.test.entities;

import java.math.BigDecimal;

public class Order {
    
    private static int counter = 0;
    private int id;
    private BigDecimal amount;  /*BigDecimal evita arrotondamenti nella rappresentazione decimale
                                e permette confronti precisi. È particolarmente adatto a importi monetari,
                                quindi va controllato esplicitamente se è null prima di confrontarlo.
                                private BigDecimal ammontare;
                                */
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
