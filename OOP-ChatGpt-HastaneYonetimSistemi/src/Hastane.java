import java.util.ArrayList;
import java.util.List;

public class Hastane {
    private List<Hasta> hastalar;
    private List<Personel> personeller;

    public Hastane(){
        hastalar = new ArrayList<>();
        personeller = new ArrayList<>();
    }

    public void hastaEkle(Hasta hasta){
        System.out.println(hasta.getIsim() + " Sisteme eklendi.");
        hastalar.add(hasta);
    }

    public void personelEkle(Personel personel){
        System.out.println(personel.getpName() + " Sisteme Eklendi!");
        personeller.add(personel);
    }

    public void hastalariListele(){
        for(Hasta hasta: hastalar){
            hasta.bilgiGoster();
        }
    }

    public void personelListe(){
        for(Personel personel : personeller){
            personel.personelInfo();
        }
    }
}
