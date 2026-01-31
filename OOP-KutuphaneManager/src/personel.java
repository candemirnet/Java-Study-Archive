public class personel extends  Kisi{
    private double maas;

    public personel(String isim, int age, double maas){
        super(isim,age);
        this.maas = maas;
    }
    @Override
    public void bilgiGoster(){
        System.out.println("Calisan Adi: " + getIsim());
        System.out.println("Calisan Yas: " + getAge());
        System.out.println("Calisan Maas: " + getMaas());
    }


    public double getMaas() {
        return maas;
    }

    public void setMaas(double maas) {
        this.maas = maas;
    }
}
