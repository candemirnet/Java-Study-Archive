import java.util.ArrayList;
import java.util.List;

public class AracManager {
    private List<Arac> aracList;
    private List<Musteri> musteriList;

    public AracManager(){
        aracList = new ArrayList<>();
        musteriList = new ArrayList<>();
    }

    public void aracEkle(Arac arac){
        aracList.add(arac);
        System.out.println(arac.plaka + " Plakali arac sisteme eklendi!");
    }

    public void aracListele(){
        System.out.println("Sistemdeki Araclar: ");
        for(Arac arac : aracList){
            arac.aracBilgiGoster();
            System.out.println("======================================");
        }
    }

    public void kiralikAracListele(){
        for(Arac arac : aracList){
            if(arac.kiralikDurum){
                arac.aracBilgiGoster();
                System.out.println("======================================");
            }
        }
    }

    public void musteriEkle(Musteri musteri){
        musteriList.add(musteri);
    }

    public void musteriListele(){
        for(Musteri musteri : musteriList){
            System.out.println("Musteri Adi: " + musteri.getIsim());
            System.out.println("Musteri Telefon: " + musteri.getTelefon());
            System.out.println("Musteri Arac Sayisi: " + musteri.getKiralikAracSayisi());
        }
    }

    public List<Arac> getAracList() {
        return aracList;
    }

    public void setAracList(List<Arac> aracList) {
        this.aracList = aracList;
    }

    public List<Musteri> getMusteriList() {
        return musteriList;
    }

    public void setMusteriList(List<Musteri> musteriList) {
        this.musteriList = musteriList;
    }
}
