public class Main {
    public static void main(String[] args) {
        Hayvan aslan = new Aslan("Berserker" ,12,true);
        Hayvan maymun = new Maymun("Cigulu", 4);
        Hayvan fil = new Fil("Ayibogan" , 18);
        BahceManager bahceManager = new BahceManager();

        Bakici bakici = new Bakici("Ali");

        bakici.hayvaniBesle(aslan);

        bahceManager.hayvanEkle(aslan);
        bahceManager.hayvanEkle(maymun);
        bahceManager.hayvanEkle(fil);
        //BahceManager.hayvanInfo();
        bahceManager.hayvanInfo();
        bahceManager.bakiciEkle(bakici);
        bahceManager.bakiciInfo();
    }
}