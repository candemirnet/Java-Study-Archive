public class TicariArac extends  Arac{
    private double yukKapasite;
    public TicariArac(String plaka, String marka, String model, double yukKapasite){
        super(plaka, marka, model);
        this.yukKapasite = yukKapasite;

    }

    @Override
    public void aracBilgiGoster(){
        System.out.println("Arac Plaka: " + getPlaka());
        System.out.println("Arac Marka: " + getMarka());
        System.out.println("Arac Model: " + getModel());
        System.out.println("Arac Yuk Kapasite: " + getYukKapasite());
    }

    public double getYukKapasite() {
        return yukKapasite;
    }

    public void setYukKapasite(double yukKapasite) {
        this.yukKapasite = yukKapasite;
    }
}
