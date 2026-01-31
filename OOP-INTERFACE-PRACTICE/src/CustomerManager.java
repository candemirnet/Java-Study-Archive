public class CustomerManager {
    Logger[] loggers;

    public CustomerManager(Logger[] loggers){
        this.loggers = loggers;
    }

    public void add(Customer customer){
        System.out.println("Musteri eklendi:" + customer.getFirstName());
        Utils.runnerLog(loggers,customer.getFirstName());
    }
}
