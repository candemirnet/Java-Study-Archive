public abstract class Personel {
    private double maas;
    private String pName;
    public Personel(double maas,String pName){
        this.maas = maas;
        this.pName = pName;
    }

    public void personelInfo(){
        System.out.println("Personel Adi: " + getpName());
        System.out.println("Personel Maas: " + getMaas());
    }

    abstract void calis();

    public double getMaas() {
        return maas;
    }

    public void setMaas(double maas) {
        this.maas = maas;
    }

    public String getpName() {
        return pName;
    }

    public void setpName(String pName) {
        this.pName = pName;
    }
}
