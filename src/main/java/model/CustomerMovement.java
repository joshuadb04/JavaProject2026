package model;
import java.util.ArrayList;
import java.util.Queue;

public class CustomerMovement {
    private ServicePoint produce;
    private ServicePoint bakery;
    private ServicePoint deli;
    private ServicePoint checkout;

    public CustomerMovement(ServicePoint produce, ServicePoint bakery, ServicePoint deli, ServicePoint checkout) {
        this.produce = produce;
        this.bakery = bakery;
        this.deli = deli;
        this.checkout = checkout;
    }


    public void createRoute(Customer customer) {

        // NEW: Keep the route unchanged while the customer is shopping.
        if (customer.getCurrentServicePoint() != null) {
            return;
        }

        ArrayList<ServicePoint> choices = new ArrayList<>();
        choices.add(produce);
        choices.add(bakery);
        choices.add(deli);
        customer.getRoute().clear();

        int visits = 1 + (int) (Math.random() * 3);


        for (int i = 0; i < visits; i++) {
            int choice = (int) (Math.random() * choices.size());
            ServicePoint aisle = choices.remove(choice);
            customer.getRoute().add(aisle);
        }

        customer.getRoute().add(checkout);
    }


    public ServicePoint enterShop(Customer customer) {
        if (customer.getCurrentServicePoint() != null) {
            return null;
        }


        Queue<ServicePoint> route = customer.getRoute();
        if (route.isEmpty()) {
            return null;
        }

        ServicePoint first = route.poll();
        first.addToQueue(customer);
        customer.setCurrentServicePoint(first);
        return first;
    }


    public ServicePoint moveCustomer(Customer customer) {

        ServicePoint current = customer.getCurrentServicePoint();
        if (current == null) {
            return null;
        }

        if (current.endService(customer) == false) {
            return null;
        }


        Queue<ServicePoint> route = customer.getRoute();
        if (route.isEmpty()) {
            customer.setCurrentServicePoint(null);
            return null;
        }


        ServicePoint next = route.poll();
        next.addToQueue(customer);
        customer.setCurrentServicePoint(next);
        return next;
    }
}
