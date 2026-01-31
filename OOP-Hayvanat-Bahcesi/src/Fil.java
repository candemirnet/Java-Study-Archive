public class Fil extends Hayvan{
    public Fil(String isim, int yas){
        super(isim, yas);
    }

    @Override
    public void sesCikar(){
        System.out.println("Filler trompet sesi cikarir!");
    }
    @Override
    public void yemekYe(){
        System.out.println("Filler ot yiyor!");
    }
}
