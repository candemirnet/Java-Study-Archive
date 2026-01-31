public class Product {
    private String urunAdi;
    private int fiyat, stok;

    public Product(String urunAdi, int fiyat, int stok) {
        this.urunAdi = urunAdi;
        this.fiyat = fiyat;
        this.stok = stok;
    }

    public boolean mevcutMu(int siparisAdet){
        return stok >= siparisAdet;
    }

    public void stokAzalt(int siparisAdet){
        if(mevcutMu(siparisAdet)){
            this.stok-= siparisAdet;
        }else{
            System.out.println("Yeterli Stok Yok!");
        }
    }

    public String getUrunAdi() {
        return urunAdi;
    }

    public void setUrunAdi(String urunAdi) {
        this.urunAdi = urunAdi;
    }

    public int getFiyat() {
        return fiyat;
    }

    public void setFiyat(int fiyat) {
        this.fiyat = fiyat;
    }

    public int getStok() {
        return stok;
    }

    public void setStok(int stok) {
        this.stok = stok;
    }
}
