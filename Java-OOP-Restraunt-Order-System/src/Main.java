public class Main {
    public static void main(String[] args) {
        Waiter waiter = new Waiter("Baran");

        Dish dish1 = new Dish("Lahmacun", 150);
        Dish dish2 = new Dish("Iskender" , 175);

        Customer customer1 = new Customer("Cengo");

        // Konsol uzerinden bir siparis alma uygulamasi yap!
        waiter.takeOrder(customer1,dish1);
        waiter.takeOrder(customer1, dish2);
        waiter.serveOrder(customer1);
    }
}