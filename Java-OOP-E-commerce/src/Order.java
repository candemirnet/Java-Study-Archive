public class Order {
   private Product product;
   private int miktar;
   private double totalPrice;

    public Order(Product product, int miktar) {
        this.product = product;
        this.miktar = miktar;
        this.totalPrice = product.getFiyat() * miktar;
    }

    public void orderInfo(){
        System.out.println("Urun adi:" + product.getUrunAdi());
        System.out.println("Miktar: " + this.miktar);
        System.out.println("Toplam Fiyat: " + this.totalPrice);
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public int getMiktar() {
        return miktar;
    }

    public void setMiktar(int miktar) {
        this.miktar = miktar;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }
}
