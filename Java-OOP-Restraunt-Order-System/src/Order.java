import java.util.ArrayList;
import java.util.List;

public class Order {
    private double totalPrice;
    private List<Dish> dishes;

    public Order(){
        dishes = new ArrayList<>();
    }

    public void addDish(Dish dish){
        dishes.add(dish);
    }

    public double calculateTotal(){
        totalPrice = 0;
        for(Dish dish : dishes){
            totalPrice+= dish.getPrice();
        }
        return totalPrice;
    }

    public void orderInfo(){
        System.out.println("Siparis Detaylari: ");
        for(Dish dish : dishes){
            dish.dishInfo();
        }
        System.out.println("Toplam Fiyat: " + calculateTotal());
    }

}
