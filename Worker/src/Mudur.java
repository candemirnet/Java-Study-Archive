public class Mudur extends  Worker{
    String departman;

    public Mudur(String name, String lastName, int id, int Maas, String departman){
        super(name, lastName, id, Maas);
        this.departman = departman;
    }

    @Override
    public void neIsYapiyor(){
        System.out.println(this.name + " Adli personelimiz " + this.departman + " adli bolumun mudurudur!");
    }

    public void calis(){
        System.out.println("Mudur calisiyor!");
    }


}
