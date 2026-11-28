package com.test.entities;

import java.math.BigDecimal;

//oggetto che uso per raccogliere entrambi i valori creati con OrderService
public class OrderSummary {

    private BigDecimal sum = BigDecimal.ZERO;
    private int counter = 0;

    public OrderSummary(BigDecimal sum, int counter) {
        this.sum = sum;
        this.counter = counter;
    }

    //genero solo i getter perchè ipoteticamente a questo punto
    //non dovrei permettere l'alterazione dei dati da parte di nessuno

    public BigDecimal getSum() {
        return sum;
    }

    public int getCounter() {
        return counter;
    }

    @Override
    public String toString() {
        return "valid order:" + counter + " total amount:" + sum;
    }
    

    

    




}
