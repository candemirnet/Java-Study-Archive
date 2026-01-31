public class Main {
    public static void main(String[] args) {

        Kutuphane kutuphane = new Kutuphane();
        Uye can = new Uye("Can", 24,"1");
        Kitap asiklarSehri = new Kitap("Asiklar Sehri", "Ahmet Can Keser");
        Kitap alacaKaranlik = new Kitap("Alacakaranlik", "Mehmet Can Keser");
        Kitap gameofThrones = new Kitap("Game Of Thrones", "Veli Can Keser");
        Kitap aliVeli4950 = new Kitap("Ali Veli 4950", "Kezban Can Keser");

        kutuphane.uyeEkle(can);
        kutuphane.uyeleriListele();
        kutuphane.kitapEkle(asiklarSehri);
        kutuphane.kitapEkle(alacaKaranlik);
        kutuphane.kitapEkle(gameofThrones);
        kutuphane.kitapEkle(aliVeli4950);
        kutuphane.kitaplariListele();

        can.kitapAl(gameofThrones);
        can.bilgiGoster();
        can.kitapVer(gameofThrones);
        can.bilgiGoster();





    }
}