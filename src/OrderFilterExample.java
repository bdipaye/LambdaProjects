import java.util.ArrayList;
import java.util.function.Predicate;

public class OrderFilterExample {
    public static void main(String[] args) {
        ArrayList<Order> orders = new ArrayList<>();
        orders.add(new Order("Alice", 250.0, false));
        orders.add(new Order("Bob", 50.0, true));
        orders.add(new Order("Charlie", 120.0, false));
        orders.add(new Order("Diana", 500.0, true));

        // Predicate: test if VIP and amount > 100
        Predicate<Order> condition = order -> order.isVIP() && order.getAmount() > 100;

        for (Order order : orders) {
            if (condition.test(order)) {
                System.out.println(order);
            }
        }
    }
}
