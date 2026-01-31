public class Main {
    public static void main(String[] args) {
        Musteri musteri = new Musteri("Can","asdas@gmail.com", 20000);
        Urun elektronik = new Elektronik("Monster v15",15000, 3);
        Urun etek = new Giyim("Kisa Etek", 1750);

        musteri.sepetEkle(elektronik);
        musteri.sepetEkle(etek);
        musteri.sepetiGoster();
        musteri.alisverisYap();
    }
}