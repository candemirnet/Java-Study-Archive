public abstract class Urun {
    protected String isim;
    protected double fiyat;

    public Urun(String isim, double fiyat){
        this.isim = isim;
        this.fiyat = fiyat;

    }

    abstract void bilgiGoster();

    public String getIsim() {
        return isim;
    }

    public void setIsim(String isim) {
        this.isim = isim;
    }

    public double getFiyat() {
        return fiyat;
    }

    public void setFiyat(double fiyat) {
        this.fiyat = fiyat;
    }
}
