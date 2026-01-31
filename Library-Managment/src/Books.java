public class Books {
    String name;
    String icerik;
    String yazar;
    int sayfaSayisi;

    public Books(String name ,String icerik, String yazar, int  sayfaSayisi){
        this.name = name;
        this.icerik = icerik;
        this.yazar = yazar;
        this.sayfaSayisi = sayfaSayisi;
    }

    public void bilgiYazdir(){
        System.out.println("Kitap Ismi: " + this.name + " Icerik: " + this.icerik + " Yazar: " + this.yazar + " Sayfa Sayisi: " + this.sayfaSayisi);
    }
}
