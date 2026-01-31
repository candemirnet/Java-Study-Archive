public class Musteri {
    private  String isim;
    private  String telefon;
    private int kiralikAracSayisi;

    public Musteri(String isim, String telefon){
        this.isim = isim;
        this.telefon = telefon;
        kiralikAracSayisi = 0;
    }

    public void aracKirala(Arac arac){
        if(arac.kiralikDurum){
            System.out.println(getIsim() + " Adli musteri " + arac.plaka + " Plakali araci kiraladi!");
            arac.setKiralikDurum(false);
            setKiralikAracSayisi(getKiralikAracSayisi() + 1);
        }else{
            System.out.println("Aracin kiralik durumu uygun degil!");
        }

    }

    public void aracIadeEt(Arac arac){
        if(getKiralikAracSayisi()>0){
            arac.setKiralikDurum(true);
            System.out.println(getIsim() + " adli musteri " + arac.getPlaka() + " adli plakayi iade etti!");
            setKiralikAracSayisi(getKiralikAracSayisi()-1);
        }else{
            System.out.println("Musterinin iade edecek bir araci yok!");
        }

    }

    public String getIsim() {
        return isim;
    }

    public void setIsim(String isim) {
        this.isim = isim;
    }

    public String getTelefon() {
        return telefon;
    }

    public void setTelefon(String telefon) {
        this.telefon = telefon;
    }

    public int getKiralikAracSayisi() {
        return kiralikAracSayisi;
    }

    public void setKiralikAracSayisi(int kiralikAracSayisi) {
        this.kiralikAracSayisi = kiralikAracSayisi;
    }
}
