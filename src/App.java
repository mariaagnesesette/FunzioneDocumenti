
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import com.test.Service.OrderService;
import com.test.entities.Order;
import com.test.entities.OrderSummary;
import com.test.entities.Status;

public class App {
    public static void main(String[] args) throws Exception {

        //prova 1 caso misto

        Order o1 = new Order(new BigDecimal("30"), Status.PAID);
        Order o2 = new Order(new BigDecimal("-20"), Status.PENDING);
        Order o3 = new Order(new BigDecimal("13"), Status.CANCELLED);
        Order o4 = new Order(new BigDecimal("0"), Status.PAID);
        Order o5 = new Order(new BigDecimal("23.987"), Status.PAID);

        List<Order> orders = new ArrayList<>();
        orders.add(o1);
        orders.add(o2);
        orders.add(o3);
        orders.add(o4);
        orders.add(o5);

        OrderSummary os1 = new OrderSummary(new BigDecimal("53.987"), 2);
        
        OrderService.verify("prova1", os1, OrderService.summarize(orders));

        System.out.println("\n" + OrderService.summarize(orders) + "\n");

        //prova 2 dati invalidi e ordini scartati
        Order o6 = new Order(new BigDecimal("23.67"), Status.CANCELLED);
        Order o7 = new Order(null, Status.PAID);
        Order o8 = new Order(null, null);
        Order o9 = new Order(new BigDecimal("-30"), Status.PAID);
        Order o10 = new Order(new BigDecimal("0"), Status.PAID);

        List<Order> orders2 = new ArrayList<>();

        orders2.add(o6);
        orders2.add(o7);
        orders2.add(o8);
        orders2.add(o9);
        orders2.add(o10);
        orders2.add(null);

        OrderSummary os2 = new OrderSummary(new BigDecimal("0"), 0);

        OrderService.verify("prova2", os2, OrderService.summarize(orders2));

        System.out.println("\n" + OrderService.summarize(orders2) + "\n");

        //prova 3 somma con decimali

        Order a = new Order(new BigDecimal("0.10"), Status.PAID);
        Order b = new Order(new BigDecimal("24.789"), Status.CANCELLED);
        Order c = new Order(null, null);
        Order d = new Order(new BigDecimal("0"), Status.PENDING);
        Order e = new Order(new BigDecimal("0.30"), Status.PAID);

        List<Order> orders3 = new ArrayList<>();

        orders3.add(a);
        orders3.add(b);
        orders3.add(c);
        orders3.add(d);
        orders3.add(e);

        OrderSummary os3 = new OrderSummary(new BigDecimal("0.40"), 2);

        OrderService.verify("prova3", os3, OrderService.summarize(orders3));

        System.out.println("\n" + OrderService.summarize(orders3) + "\n");

        //prova 4 lista null

        OrderSummary os4 = new OrderSummary(new BigDecimal("0"), 0);

        OrderService.verify("prova4", os4, OrderService.summarize(null));

        System.out.println("\n" + OrderService.summarize(null));


    }
}
