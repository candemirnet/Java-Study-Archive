public class Asistan extends Akademisyen{
    protected String yukseklisans;

    public Asistan(String adSoyad, String eposta, String telefon, String bolum, String gorevler, String ders, String yukseklisans) {
        super(adSoyad, eposta, telefon, bolum, gorevler, ders);
        this.yukseklisans = yukseklisans;
    }

    public String getYukseklisans() {
        return yukseklisans;
    }

    public void setYukseklisans(String yukseklisans) {
        this.yukseklisans = yukseklisans;
    }

    @Override
    public void derseGir(){
        System.out.println(getAdSoyad() + " " + getDers() + " Dersine asistan olarak girdi");
    }


}
