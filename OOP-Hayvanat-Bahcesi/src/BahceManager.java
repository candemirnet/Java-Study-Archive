import java.util.ArrayList;
import java.util.List;

public class BahceManager {
    private  List<Hayvan> hayvanList;
    private List<Bakici> bakiciList;

    public BahceManager(){
        hayvanList = new ArrayList<>();
        bakiciList = new ArrayList<>();
    }

    public void hayvanInfo(){
        System.out.println("Hayvanat Bahcesindeki hayvan isimleri:");
        for(Hayvan hayvans : hayvanList){
            System.out.println(hayvans.getIsim());
        }
    }
    public void hayvanEkle(Hayvan hayvan){
        System.out.println("Hayvan Listeye Eklendi!");
        hayvanList.add(hayvan);
    }

    public void bakiciEkle(Bakici bakici){
        System.out.println(bakici.getbIsim() + " Adli bakici Listeye eklendi!");
        bakiciList.add(bakici);
    }

    public void bakiciInfo(){
        System.out.println("Bahcedeki Bakicilar: ");
        for(Bakici bakici : bakiciList){
            System.out.println(bakici.getbIsim());
        }
    }




}
