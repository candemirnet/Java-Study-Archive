import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner imp = new Scanner(System.in);
        boolean asalMi = false;
        System.out.println("ASAL BULMA UYGULAMASI");
        System.out.print("Lütfem, Bir sayı Giriniz");

        int sayi = imp.nextInt();

        for(int i=2; i<sayi; i++){
            if(sayi % i ==0){
                asalMi = false;
                break;
            }else{
                asalMi = true;
            }

        }
        if(asalMi){
            System.out.println("Girdiğiniz Sayı Asaldır");
        }else{
            System.out.println("Girdiğiniz sayi Asal Değildir");
        }
    }
}