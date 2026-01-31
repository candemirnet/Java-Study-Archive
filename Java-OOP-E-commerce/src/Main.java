public class Main {
    public static void main(String[] args) {
        Product laptop = new Product("Laptop", 20000, 3);
        Product phone = new Product("Telefon" , 5000,10);

        Customer customer = new Customer("Berat" , "Berat@gmail.com");

        ShoppingCart cart = new ShoppingCart();

        cart.addOrder(new Order(laptop,2));
        cart.addOrder(new Order(phone,1));

        cart.sepetInfo();


        System.out.println("Toplam Tutar: " + cart.getTotalPrice());

        Payment payment = new CreditCardPayment(cart.getTotalPrice(), "1234-123123-1123");
        payment.makePayment();


    }
}