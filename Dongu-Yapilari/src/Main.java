import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        /*
        While Döngüsü
         */
        int i = 1;
        int k ;
        System.out.println("Program Başladı");
        while( i <= 5){
            System.out.println(i);
            k = 1;
            while( k < 10){
                System.out.print(k + " , ");
                k++;
            }
            System.out.println();
            i++;
        }
        System.out.println("Program Bitti");

        int password;
        boolean  isPasswordSucces = false;
        Scanner imp = new Scanner(System.in);


        while(!isPasswordSucces){
            System.out.println("Şifre Giriniz: ");
            password = imp.nextInt();
            if (password == 123){
                System.out.println("Doğru");
                isPasswordSucces = true;
            }else{
                System.out.println("Yanlış");
            }
        }

    }
}