public class Calisan {
    protected String adSoyad;
    protected String eposta;
    protected String telefon;

    public String giris(){
        return this.adSoyad + " Giris Yapti";
    }

    public Calisan(String adSoyad, String eposta, String telefon) {
        this.adSoyad = adSoyad;
        this.eposta = eposta;
        this.telefon = telefon;
    }

    public String getAdSoyad() {
        return adSoyad;
    }

    public void setAdSoyad(String adSoyad) {
        this.adSoyad = adSoyad;
    }

    public String getEposta() {
        return eposta;
    }

    public void setEposta(String eposta) {
        this.eposta = eposta;
    }

    public String getTelefon() {
        return telefon;
    }

    public void setTelefon(String telefon) {
        this.telefon = telefon;
    }

    public static void listele(Calisan[] girisYapanlar){
        for(Calisan c: girisYapanlar){
            System.out.println(c.giris());
        }
    }
}
