public class Maymun extends Hayvan{
    public Maymun(String isim, int yas){
        super(isim, yas);
    }

    @Override
    public void sesCikar(){
        System.out.println("Maymunlar Ciglik Atar!");
    }

    @Override
    public void yemekYe(){
        System.out.println("Maymunlar Meyve yiyor");
    }
}
