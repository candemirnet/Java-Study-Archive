
public class Main {
    public static void main(String[] args) {
        Logger[] loggers = {new SmsLogger(), new EmailLogger()};
        Customer customer = new Customer("Can" , "Demir", 1);
        CustomerManager customerManager = new CustomerManager(loggers);
        customerManager.add(customer);
    }
}