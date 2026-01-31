public class Ders {
    private String dersAdi , ogretmenAdi;
    private int kredi;

    public Ders(String dersAdi, String ogretmenAdi, int kredi) {
        this.dersAdi = dersAdi;
        this.ogretmenAdi = ogretmenAdi;
        this.kredi = kredi;
    }

    public String getDersAdi() {
        return dersAdi;
    }

    public void setDersAdi(String dersAdi) {
        this.dersAdi = dersAdi;
    }

    public String getOgretmenAdi() {
        return ogretmenAdi;
    }

    public void setOgretmenAdi(String ogretmenAdi) {
        this.ogretmenAdi = ogretmenAdi;
    }

    public int getKredi() {
        return kredi;
    }

    public void setKredi(int kredi) {
        this.kredi = kredi;
    }
}
