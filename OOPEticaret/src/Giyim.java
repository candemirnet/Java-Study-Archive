public class Giyim extends Urun{
    public Giyim(String ad, double fiyat){
        super(ad, fiyat);
    }

    @Override
    public double kdvHesapla() {
        return getFiyat() * 0.1;
    }
}
