public class Customer {
    private String cName;
    private Order order;

    public Customer(String cName){
        this.cName = cName;
        this.order = new Order();
    }

    public void customerInfo(){
        System.out.println("Musteri Adi: "  + cName);
        order.orderInfo();
    }

    public String getcName() {
        return cName;
    }

    public void setcName(String cName) {
        this.cName = cName;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }
}
