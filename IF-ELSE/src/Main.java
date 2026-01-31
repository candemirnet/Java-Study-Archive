import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        String ad, soyad;
        double not1,not2,not3, sonuc;
        Scanner imp = new Scanner(System.in);

        System.out.print("Lütfen Adınızı giriniz giriniz");
        ad = imp.next();
        System.out.println("Lütfen Soyadınızı Giriniz");
        soyad = imp.next();
        System.out.print("1. Notu Giriniz: ");
        not1 = imp.nextDouble();
        System.out.print("2. Notu Giriniz: ");
        not2 = imp.nextDouble();
        System.out.print("3. Notu Giriniz: ");
        not3 = imp.nextDouble();
        sonuc = (not1 +not2 +not3)/3;

        if(sonuc<50.00){
            System.out.println("Sayın " + ad +soyad +" Kaldınız");
        }else if(sonuc>=50.00 && sonuc<75.00){
            System.out.println("Sayın " + ad + soyad + " Ortalama puan ile geçtiniz");
        }else{
            System.out.println("Tebrikler Sayın " + ad + soyad +" Yüksek derece ile geçtiniz");
        }


    }
}