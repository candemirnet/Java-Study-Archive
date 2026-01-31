public class Hasta extends Kullanici{
    private String hastalik;
    Doktor doktor;

    public Hasta(String isim, int yas, String telefon, String hastalik){
        super(isim, yas, telefon);
        this.hastalik = hastalik;
    }

    @Override
    public void bilgiGoster(){
        System.out.println("Hasta Bilgisi: ");
        System.out.println("Isim: " + getIsim());
        System.out.println("Yas: " + getYas());
        System.out.println("Telefon: " + getTelefon());
        System.out.println("Hastalik: " + getHastalik());
        System.out.println("===================================");
    }

    public void tedaviOl(){
        if(doktor!= null){
            doktor.muayeneEt(this);
        }else{
            System.out.println("Hastanin doktoru yok!");
        }
    }

    public void doktorBelirle(Doktor doktor){
        this.doktor = doktor;
    }

    public String getHastalik() {
        return hastalik;
    }

    public void setHastalik(String hastalik) {
        this.hastalik = hastalik;
    }
}
