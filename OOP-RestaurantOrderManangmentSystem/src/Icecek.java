public class Icecek extends Urun{

    private boolean buzluMu;

    public Icecek(String isim, double fiyat, boolean buzluMu){
        super(isim,fiyat);
        this.buzluMu = buzluMu;
    }

    @Override
    public void bilgiGoster(){
        System.out.println("Icecek Adi: " + getIsim());
        System.out.println("Icecek Fiyati: " + getFiyat());
    }

    public boolean isBuzluMu() {
        return buzluMu;
    }

    public void setBuzluMu(boolean buzluMu) {
        this.buzluMu = buzluMu;
    }
}
