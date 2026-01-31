import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        int toplam=0;
        // FOR DONGUSU
        /*
        for (int i = baslangıç; kosul; arttırma){

        }
         */

        // 1 den 10 a kadar sayıları ekrana yazdırma

        /*for(int i =1; i <=10; i++){
            System.out.println(i);
        }
         */

        //1 den 10 kadar olan çift sayılar

        /*
        for (int i= 1; i<=10; i++){
            if(i % 2 == 0){
                System.out.println(i);
            }

        }
         */

        // 1 den 10 a kadar olan tek sayılar
        /*
        for(int i = 1; i <= 10; i++){
            if(i % 2 ==1){
                System.out.println(i);
            }
        }
         */


        // 1 den 10 a kadar olan çift sayıların toplamı
        /*


        for(int i =1; i<=10; i++){
            if(i%2==0){
                toplam +=i;
            }
        }
        System.out.println(toplam);
         */

        // 1 den 10 a kadar olan tek sayıların toplamı

        /*
        for(int i = 1; i <=10; i++){
            if(i %2 ==1){
                toplam+=i;
            }
        }
        System.out.println(toplam);

         */

        /*
        for(int i =1; i<=10; i++){

            if(i%2==1){
                System.out.println(i);
            }else{
                System.out.println("Can");
            }

        }

         */

        int sayi1,fakt=1;
        Scanner imp = new Scanner(System.in);
        System.out.print("Sayı Giriniz: ");
        sayi1 = imp.nextInt();
        for(int i =1; i<=sayi1; i++){
            fakt*=i;
        }
        System.out.println(sayi1 +"! Değeri: " +fakt);
    }
}