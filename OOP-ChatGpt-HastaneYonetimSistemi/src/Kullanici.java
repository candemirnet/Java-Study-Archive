public abstract class Kullanici {
    private String isim;
    private int yas;
    private String telefon;

    public Kullanici(String isim, int yas, String telefon){
        this.isim = isim;
        this.telefon = telefon;
        this.yas = yas;
    }

    abstract void bilgiGoster();

    public String getIsim() {
        return isim;
    }

    public void setIsim(String isim) {
        this.isim = isim;
    }

    public int getYas() {
        return yas;
    }

    public void setYas(int yas) {
        this.yas = yas;
    }

    public String getTelefon() {
        return telefon;
    }

    public void setTelefon(String telefon) {
        this.telefon = telefon;
    }
}
