public class Main {
    public static void main(String[] args) {
        Hastane hastane = new Hastane();

        Hasta hasta1 = new Hasta("Can", 23,"05123123", "Ishal");

        Doktor doktor1 = new Doktor(25000,"Cem","Bagirsak");

        Personel hemsire1 = new Hemsire(17500,"Ebru");

        hastane.hastaEkle(hasta1);
        hastane.personelEkle(doktor1);
        hastane.personelEkle(hemsire1);

        //hastane.hastalariListele();

        hastane.personelListe();

        hasta1.doktorBelirle(doktor1);
        hasta1.tedaviOl();
    }
}