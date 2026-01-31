import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        int a,fakt=1, sum=1;
        Scanner imp = new Scanner(System.in);
        System.out.print("Sayı Giriniz: ");
        a = imp.nextInt();

       while (fakt <= a){
           sum = sum*fakt;
           fakt++;

       }
        System.out.println(sum);
    }
}
