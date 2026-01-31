public class Doktor extends Personel{
    private String uzmanlikAlani;

    public Doktor(double maas,String pName, String uzmanlikAlani){
        super(maas,pName);
        this.uzmanlikAlani = uzmanlikAlani;
    }


    @Override
    public void calis(){
        System.out.println("Doktor calisiyor!");
    }

    public void muayeneEt(Hasta hasta){
        System.out.println("Doktor " + getpName() +  " " + hasta.getIsim() + " Adli hastayi muayene ediyor!");
    }

    public String getUzmanlikAlani() {
        return uzmanlikAlani;
    }

    public void setUzmanlikAlani(String uzmanlikAlani) {
        this.uzmanlikAlani = uzmanlikAlani;
    }
}
