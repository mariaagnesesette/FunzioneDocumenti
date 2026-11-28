package com.test.Service;

import java.math.BigDecimal;
import java.util.List;

import com.test.entities.Order;
import com.test.entities.OrderSummary;
import com.test.entities.Status;

public class OrderService {

    public static boolean validAmount(BigDecimal amount) {
        return amount != null && amount.compareTo(BigDecimal.ZERO) > 0;
    } // controllo che l'ammontare dell'ordine non possa essere ne null
      // ne minore o uguale a 0.
      // uso compare to perchè mi compara il valore (anche se fosse una String)
      // e non la scala che verrbbe fatta con equals. io ho bisogno solo di sapere se
      // il suo valore
      // è superiore a 0

    public static OrderSummary summarize(List<Order> orders) { // metodo per filtarer i dati e trasformarli nel mio
                                                               // nuovo oggetto

        BigDecimal sum = BigDecimal.ZERO;
        int count = 0;

        if (orders == null) {
            return  new OrderSummary(new BigDecimal("0"), 0);
        }

        for (Order order : orders) {
            if (order != null && order.getStatus() == Status.PAID && validAmount(order.getAmount())) {

                count++;
                sum = sum.add(order.getAmount()); // order.getAmount();

            }

        }

        return new OrderSummary(sum, count);

    }

    //metodo di verifica valori attesi e valori "reali"

    public static void verify(String testName, OrderSummary atteso, OrderSummary reale){
        if(atteso.getSum().compareTo(reale.getSum()) == 0 && atteso.getCounter() == reale.getCounter()){
            System.out.println(testName + ": atteso = " + atteso.toString() + ", reale = " + reale.toString() + "\ncorrect output");
        }else{
            System.out.println(testName + ": atteso = " + atteso.toString() + ", reale = " + reale.toString() + "\nincorrect output");
        }
    }

}
