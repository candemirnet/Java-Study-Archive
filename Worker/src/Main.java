public class Main {
    public static void main(String[] args) {
           Mudur m1 = new Mudur("Asli" , "Kocagot" ,1,15000,"Insan Kaynaklari");
           WorkerManager manager = new WorkerManager();
           manager.whatJob(m1);

           Asci a1 = new Asci("Mehmet" ,"Kocayarak",2,8500);
           manager.whatJob(a1);

           manager.zamYap(m1,2500);
           
    }
}