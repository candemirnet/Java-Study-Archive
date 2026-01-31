public class WorkerManager {
    public void whatJob(Worker worker){
        worker.neIsYapiyor();
        worker.calis();
    }

    public void zamYap(Worker worker, int zamMiktari){
        worker.setMaas(worker.getMaas() + zamMiktari);
        System.out.println(worker.getName() + " Adli personele " + zamMiktari + " TL zam yapilmistir");
        System.out.println("Personelin guncel maasi: " + worker.getMaas());
    }
}
