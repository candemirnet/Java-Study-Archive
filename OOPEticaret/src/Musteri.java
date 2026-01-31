public class Musteri extends Kullanici{
    private double para;
    Sepet sepet;

    public Musteri(String isim, String email, double para){
        super(isim, email);
        sepet = new Sepet();
        this.para = para;
    }

    public void sepetEkle(Urun urun){
        sepet.urunEkle(urun);
    }

    public void sepetiGoster(){
        sepet.sepetiGoster();

    }

    @Override
    void alisverisYap() {
        if(para >= sepet.toplamFiyat()){
            System.out.println("Alisverisinizde bizi sectiniginiz icin tesekkur ederiz!");
            sepet.satinAlmaInfo();
        }else{
            System.out.println("Bakiye yetersiz fakir pic");
        }
    }

    public double getPara() {
        return para;
    }

    public void setPara(double para) {
        this.para = para;
    }
}
