public class Bakici {
    private String bIsim;

    public Bakici(String bIsim){
        this.bIsim = bIsim;
    }

    public void hayvaniBesle(Hayvan hayvan){
        System.out.println(getbIsim() + " adli bakici " + hayvan.getIsim() +  " adli hayvani besliyor!");
        hayvan.yemekYe();
    }

    public void hayvaninSesi(Hayvan hayvan){
        System.out.println("Bakici " + hayvan.getIsim() + " adli hayvanin sesini dinliyor");
        hayvan.sesCikar();
    }

    public String getbIsim() {
        return bIsim;
    }

    public void setbIsim(String bIsim) {
        this.bIsim = bIsim;
    }
}
