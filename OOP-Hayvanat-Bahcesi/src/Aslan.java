public class Aslan extends Hayvan{
    private boolean vahsi;

    public Aslan(String isim, int yas, boolean vahsi){
        super(isim, yas);
        this.vahsi = vahsi;
    }

    @Override
    public void sesCikar(){
        System.out.println("Aslanlar kukrer");
    }
    @Override
    public void yemekYe(){
        System.out.println(getIsim() + " Adli aslan et yiyor");
    }

    public boolean isVahsi() {
        return vahsi;
    }

    public void setVahsi(boolean vahsi) {
        this.vahsi = vahsi;
    }
}
