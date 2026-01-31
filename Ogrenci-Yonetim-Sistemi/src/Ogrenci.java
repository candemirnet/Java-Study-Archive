import java.util.ArrayList;
import java.util.Scanner;

public class Ogrenci {
    private String isim;
    private int ogrenciID;
    private ArrayList<Ders> dersler;
    Scanner scan = new Scanner(System.in);

    public Ogrenci(String isim, int ogrenciID) {
        this.isim = isim;
        this.ogrenciID = ogrenciID;
        this.dersler = new ArrayList<>();
    }

    public void dersEkle(Ders ders){
        dersler.add(ders);
    }

    public void dersSil(Ders ders){
        dersler.remove(ders);
    }

    public void ogrenciBilgi(){
        System.out.println("Isim: " + this.isim);
        System.out.println("Ogrenci Numarasi: " + this.ogrenciID);
        System.out.println("Dersler: ");
        for(Ders ders: dersler){
            System.out.println("- " + ders.getDersAdi() + " || " + " Kredi: " + ders.getKredi());
        }
    }

}
