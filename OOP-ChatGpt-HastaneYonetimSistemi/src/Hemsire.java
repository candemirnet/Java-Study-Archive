public class Hemsire extends Personel{

    public Hemsire(double maas,String pName){
        super(maas,pName);
    }

    public void yardimEt(Doktor doktor){
        System.out.println("Hemsire " + getpName() + " " + doktor.getpName() + " doktora yardim ediyor!");
    }

    @Override
    public void calis(){
        System.out.println("Hemsire Calisiyor!");
    }
}
