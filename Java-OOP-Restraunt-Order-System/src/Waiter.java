public class Waiter {
    private String name;

    public Waiter(String name) {
        this.name = name;
    }

    public void takeOrder(Customer customer, Dish dish){
        customer.getOrder().addDish(dish);
        System.out.println(name + " Siparisi aldi: " + dish.getName());
    }

    public void serveOrder(Customer customer){
        System.out.println(name + " siparisi teslim ediyor!");
        customer.customerInfo();
    }
}
