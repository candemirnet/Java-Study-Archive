import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        int sayi1;
        boolean asalMi = false;
        Scanner imp = new Scanner(System.in);
        System.out.print("Sayı Giriniz: ");
        sayi1= imp.nextInt();

        for(int i= 2; i<sayi1; i++){
            if(sayi1 % i == 0){
                asalMi=true;
            }
        }
        if(asalMi){
            System.out.println(sayi1 + " Asal Sayı Değildir");
        }else{
            System.out.println(sayi1 + " Asal Sayıdır");
        }


    }
}