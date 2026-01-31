import java.util.ArrayList;
import java.util.List;

public class Sepet {
    private List<Urun> urunler;

    public Sepet() {
       this.urunler = new ArrayList<>();
    }

    public void urunEkle(Urun urun){
        System.out.println(urun.getAd() + " Sepete Eklendi");
        urunler.add(urun);
    }

    public void sepetiGoster(){
        for(Urun urun: urunler){
            System.out.println("Urun Adi: " + urun.getAd());
            System.out.println("Urun Fiyati: " + urun.getFiyat());
            System.out.println("Urun Kdv Miktari: " + urun.kdvHesapla());
            System.out.println("====================================");
            toplamFiyat();
        }
    }
    public void satinAlmaInfo(){
        System.out.println("Satin Alinan Urunler: ");
        for(Urun urun: urunler){
            System.out.println(urun.getAd() + " Fiyat: " + urun.getFiyat());
        }


    }

    public double toplamFiyat(){
        double fiyat =0;
        for(Urun urun: urunler){
            fiyat+= urun.getFiyat() + urun.kdvHesapla();
        }
        System.out.println("Toplam Fiyat: " + fiyat);
        return fiyat;
    }

    public List<Urun> getUrunler() {
        return urunler;
    }

    public void setUrunler(List<Urun> urunler) {
        this.urunler = urunler;
    }
}

