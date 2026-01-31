import java.util.ArrayList;

public class Siparis {
    private ArrayList<Urun> urunler;

    public Siparis(){

        urunler= new ArrayList<>();
    }

    public void urunEkle(Urun urun){
        System.out.println(urun.getIsim() + " Siparise eklendi!");
        urunler.add(urun);
    }

    public void siparisBilgisi(){
        System.out.println("Siparis Detaylari: ");
        double toplam = 0;
        for(Urun urun: urunler){
            urun.bilgiGoster();
            toplam+= urun.getFiyat();
        }
        System.out.println("Toplam tutar " + toplam + " TL");
    }
}
