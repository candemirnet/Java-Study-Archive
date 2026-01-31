public class Uye extends Kisi{
    private String uyeID;
    private int kitapSayisi;
    public  Uye(String isim, int age, String uyeID){
        super(isim,age);
        this.uyeID = uyeID;
        kitapSayisi = 0;
    }

    @Override
    public void bilgiGoster(){
        System.out.println("Uye Adi: " + getIsim());
        System.out.println("Uye yas: " + getAge());
        System.out.println("Uye Id: " + getUyeID());
        System.out.println("Uye alinan kitap sayisi: " + getKitapSayisi());
    }

    public void kitapAl(Kitap kitap){
        System.out.println(getIsim() + " Adli uye " + kitap.getKitapAdi() + " Adli kitap aldi!");
        kitap.setMevcut(false);
        kitapSayisi+=1;
    }

    public void kitapVer(Kitap kitap){
        System.out.println(getIsim() + " Adli uye " + kitap.getKitapAdi() + " Adli kitap teslim etti!");
        kitap.setMevcut(true);
        kitapSayisi-=1;
    }

    public String getUyeID() {
        return uyeID;
    }

    public void setUyeID(String uyeID) {
        this.uyeID = uyeID;
    }

    public int getKitapSayisi() {
        return kitapSayisi;
    }

    public void setKitapSayisi(int kitapSayisi) {
        this.kitapSayisi = kitapSayisi;
    }


}
