public class Elektronik extends Urun{
    private int garantiSuresi;

    public Elektronik(String ad, double fiyat, int garantiSuresi) {
        super(ad, fiyat);
        this.garantiSuresi = garantiSuresi;
    }

    @Override
    public double kdvHesapla() {
        return getFiyat() * 0.15;
    }

    public int getGarantiSuresi() {
        return garantiSuresi;
    }

    public void setGarantiSuresi(int garantiSuresi) {
        this.garantiSuresi = garantiSuresi;
    }
}
