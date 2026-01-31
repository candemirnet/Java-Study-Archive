public class Roman extends Books{
    String konu;
    public Roman(String name, String icerik, String yazar, int sayfaSayisi, String konu){
        super(name, icerik , yazar , sayfaSayisi);
        this.konu = konu;

    }

    public void bilgiYazdir(){
        super.bilgiYazdir();
        System.out.println("Konu: " + this.konu) ;
    }
}
