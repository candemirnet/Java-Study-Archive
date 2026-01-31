public abstract class Arac {
    protected String plaka;
    protected String marka;
    protected String model;
    protected boolean kiralikDurum;

    public Arac(String plaka, String marka, String model){
        this.plaka = plaka;
        this.marka = marka;
        this.model = model;
        kiralikDurum = true;
    }

    abstract  void aracBilgiGoster();

    public String getPlaka() {
        return plaka;
    }

    public void setPlaka(String plaka) {
        this.plaka = plaka;
    }

    public String getMarka() {
        return marka;
    }

    public void setMarka(String marka) {
        this.marka = marka;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public boolean isKiralikDurum() {
        return kiralikDurum;
    }

    public void setKiralikDurum(boolean kiralikDurum) {
        this.kiralikDurum = kiralikDurum;
    }
}
