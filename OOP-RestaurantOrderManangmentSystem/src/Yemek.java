public class Yemek extends Urun{

    private boolean vejeteryenMi;
    public Yemek(String isim, double fiyat, boolean vejeteryenMi){
        super(isim, fiyat);
        this.vejeteryenMi = vejeteryenMi;

    }

    @Override
    public void bilgiGoster(){
        System.out.println("Yemek Adi: " + getIsim());
        System.out.println("Yemek Fiyati: " + getFiyat());
    }
}
