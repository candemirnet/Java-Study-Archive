public class HesapMakinesi {
    public int sayi1, sayi2;
    public String renk;

    // Constructor
    HesapMakinesi(){
        // overloading yaparak eleman istemeyen hali
    }
    HesapMakinesi(int sayi1, int sayi2, String renk){
        this.sayi1 = sayi1;
        this.sayi2 = sayi2;
        this.renk= renk;
    }
    // Sinifin Metodlari(Fonksiyonlar)

    public int topla(){
        return sayi1 + sayi2;
    }
    public int cikarma(){
        return sayi1 - sayi2;
    }
    public int carpma(){
        return sayi1 * sayi2;
    }
    public int bolme(){
        return sayi1 / sayi2;
    }
}
