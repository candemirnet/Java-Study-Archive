public class Kitap {
    private String kitapAdi;
    private String yazar;
    private boolean mevcut;

    public Kitap(String kitapAdi, String yazar){
        this.kitapAdi = kitapAdi;
        this.yazar = yazar;
        mevcut = true;
    }

    public void durumGoster(){
        if(mevcut){
            System.out.println(getKitapAdi() + " Adli kitap mevcut");
        }else{
            System.out.println(getKitapAdi() + " Adli kitap mevcut degil");
        }
    }

    public String getKitapAdi() {
        return kitapAdi;
    }

    public void setKitapAdi(String kitapAdi) {
        this.kitapAdi = kitapAdi;
    }

    public String getYazar() {
        return yazar;
    }

    public void setYazar(String yazar) {
        this.yazar = yazar;
    }

    public boolean isMevcut() {
        return mevcut;
    }

    public void setMevcut(boolean mevcut) {
        this.mevcut = mevcut;
    }
}
