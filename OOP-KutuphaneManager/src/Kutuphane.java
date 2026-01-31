import java.util.ArrayList;
import java.util.List;

public class Kutuphane {
    private List<Kitap> kitapList;
    private List<Kisi> kisiList;

    public Kutuphane(){
        kitapList = new ArrayList<>();
        kisiList = new ArrayList<>();
    }

    public void kitapEkle(Kitap kitap){
        System.out.println(kitap.getKitapAdi() + " Adli kitap Kutuphaneye Eklendi!");
        kitapList.add(kitap);
    }

    public void kitapCikar(Kitap kitap){
        System.out.println(kitap.getKitapAdi() + " Adli Kitap Kutuphaneden Cikarildi!");
        kitapList.remove(kitap);
    }

    public void uyeEkle(Uye uye){
        System.out.println(uye.getIsim() + " adli kisiyi kutuphaneye eklendi");
        kisiList.add(uye);
    }

    public void uyeSil(Uye uye){
        System.out.println(uye.getIsim() + " adli kisiyi kutuphaneden silindi!");
        kisiList.remove(uye);
    }

    public void kitaplariListele(){
        System.out.println("Kutuphanedeki Kitaplar:");
        for(Kitap kitap: kitapList){
            System.out.println("Kitap Adi: " + kitap.getKitapAdi());
            System.out.println("Kitap Yazari: " + kitap.getYazar());
            System.out.println("=============================");
        }
    }

    public void uyeleriListele(){
        System.out.println("Kutuphanedeki Mevcut Uyeler:");
        for(Kisi kisi: kisiList){
            System.out.println("Uye Adi: " + kisi.getIsim());
            System.out.println("=============================");
        }
    }

    public List<Kitap> getKitapList() {
        return kitapList;
    }

    public void setKitapList(List<Kitap> kitapList) {
        this.kitapList = kitapList;
    }

    public List<Kisi> getKisiList() {
        return kisiList;
    }

    public void setKisiList(List<Kisi> kisiList) {
        this.kisiList = kisiList;
    }
}
