public class Main{
    public static void main(String[] args){
        // SinifAdi objeAdi = new SinifAdi();
        HesapMakinesi makine = new HesapMakinesi(1,3,"siyah");
        makine.sayi1 =10;
        makine.sayi2= 20;

        System.out.println(makine.sayi1 + "-" + makine.sayi2);

        HesapMakinesi makine2= new HesapMakinesi();
        makine2.sayi1 = 20;
        //System.out.println(makine2.sayi1);

        // Constructor (Yapici)

        HesapMakinesi m1 = new HesapMakinesi(10,5,"kirmizi");
        int islem = m1.topla();
        System.out.println(islem);

        HesapMakinesi m2 = new HesapMakinesi(20,3,"mavi");
        System.out.println(m2.topla());

    }
}