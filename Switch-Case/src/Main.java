import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner imp = new Scanner(System.in);
        int not1, not2, not3, sonuc;

        System.out.print("Birinci notunuzu giriniz: ");
        not1 = imp.nextInt();
        System.out.print("İkinci notunuzu giriniz: ");
        not2 = imp.nextInt();
        System.out.print("Üçüncü notunuzu giriniz: ");
        not3 = imp.nextInt();

        sonuc = (not1 + not2+ not3)/3;

        switch(sonuc){
            case 10:
            case 20:
            case 30:
            case 40:
            case 50:
                System.out.println(sonuc + " Puan ile kaldınız");
                break;
            case 51:
            case 60:
                System.out.println(sonuc +" puan ile geçtiniz");
                break;
            case 70:
            case 80:
            case 90:
            case 100:
                System.out.println(sonuc + " Puan ile üstün başarı ile geçtiniz");
                break;

        }

    }
}