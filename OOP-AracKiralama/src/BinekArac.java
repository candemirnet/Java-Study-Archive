public class BinekArac extends Arac{
    private int yolcuKapasite;
    public BinekArac(String plaka, String marka, String model, int yolcuKapasite){
        super(plaka,marka,model);
        this.yolcuKapasite = yolcuKapasite;
    }

    @Override
    public void aracBilgiGoster(){
        System.out.println("Arac Plaka: " + getPlaka());
        System.out.println("Arac Marka: " + getMarka());
        System.out.println("Arac Model: " + getModel());
        System.out.println("Arac Yolcu Kapasite: " + getYolcuKapasite());
    }

    public int getYolcuKapasite() {
        return yolcuKapasite;
    }

    public void setYolcuKapasite(int yolcuKapasite) {
        this.yolcuKapasite = yolcuKapasite;
    }
}
