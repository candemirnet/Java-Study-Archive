import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        double km = 1.609344;

        Scanner scan  = new Scanner(System.in);
        System.out.print("Mil degerini giriniz: ");
        double mil = scan.nextDouble();
        double sonuc = km*mil;
        System.out.println(sonuc);
    }
}