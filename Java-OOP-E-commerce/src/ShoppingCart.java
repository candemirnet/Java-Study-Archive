import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {
    private List<Order> orders;

    public ShoppingCart(){
        this.orders= new ArrayList<>();
    }

    public void addOrder(Order order){
        if(order.getProduct().mevcutMu(order.getMiktar())){
            orders.add(order);
            order.getProduct().stokAzalt(order.getMiktar());
            System.out.println(order.getMiktar() + " adet " + order.getProduct().getUrunAdi() + " sepete eklendi");
        }else{
            System.out.println("Stok yetersiz! urun eklenemedi.");
        }
    }

    public void sepetInfo(){
        System.out.println("Sepetteki Urunler:");
        for(Order order: orders){
            order.orderInfo();
        }
    }

    public double getTotalPrice(){
        double total = 0;
        for(Order order: orders){
            total += order.getTotalPrice();
        }
        return total;
    }
}
