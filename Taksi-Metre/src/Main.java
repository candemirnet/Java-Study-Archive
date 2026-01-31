import java.util.Scanner;
public class Main{
    public static void main(String[] args) {
        int km;
        double kmbasi = 2.20, toplam, acilis = 10;

        Scanner inp = new Scanner(System.in);

        System.out.print("Mesafeyi KM Cinsinden Giriniz : ");
        km = inp.nextInt();
        toplam = acilis + (km * kmbasi);
        toplam = (toplam < 20) ? 20 : toplam;

        System.out.print("Toplam Tutar :" + toplam + " TL");




    }
}