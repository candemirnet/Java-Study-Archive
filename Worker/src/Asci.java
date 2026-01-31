public class Asci extends  Worker{


    public Asci(String name, String lastName, int id, int maas) {
        super(name, lastName, id, maas);
    }

    @Override
    public void neIsYapiyor(){
        System.out.println("Ascilar calisanlara yemek hazirlar");
    }
}
