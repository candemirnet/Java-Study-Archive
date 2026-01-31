import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
      /*  int a = 2451, basamakSayisi=0, numberCounter=0;

        // basamak sayısı bulma işlemi
        while(a!=0){
            a = a/10;
            numberCounter+=1;
        }
        // Bir sayının son basamağını bulma*/
        Scanner imp = new Scanner(System.in);
        System.out.print("Sayı Giriniz: ");
        int num = imp.nextInt();
        int basNumber= 0, tempNumber = num;
        int basValue, result=0, basPow;

        while(tempNumber!=0){
            tempNumber /=10;
            basNumber++;
        }
        tempNumber=num;

        while(tempNumber!=0){
            basValue = tempNumber %10;
            basPow=1;
            for(int i =1; i<=basNumber; i++){
                basPow*=basValue;
            }
            result+=basPow;
            tempNumber /=10;
        }
        if(result == num){
            System.out.println(num + " Sayısı bir Armstrong sayıdır");
        }else{
            System.out.println(num + " Sayısı Bir Armstrong sayı değildir.");
        }


    }
}