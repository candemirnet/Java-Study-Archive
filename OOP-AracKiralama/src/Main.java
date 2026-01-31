public class Main {
    public static void main(String[] args) {
        AracManager aracManager= new AracManager();
        Musteri can = new Musteri("Can" , "051231231");
        Musteri berk = new Musteri("berk" , "058123120");
        Arac bmwm4 = new BinekArac("34 bf 678", "Bmw","M4", 5);
        Arac bmwm3 = new BinekArac("34 bf 677", "Bmw","M3", 5);
        Arac bmwm5 = new BinekArac("34 bf 676", "Bmw","M2", 5);
        Arac fiatDoblo = new TicariArac("06 yhs 12", "Fiat" , "Doblo" , 150);

        aracManager.aracEkle(bmwm4);
        aracManager.aracEkle(bmwm3);
        aracManager.aracEkle(bmwm5);
        aracManager.aracEkle(fiatDoblo);
        aracManager.musteriEkle(can);

        aracManager.musteriListele();
        can.aracKirala(bmwm4);
        aracManager.musteriListele();


        //aracManager.aracListele();
        //aracManager.kiralikAracListele();


    }
}