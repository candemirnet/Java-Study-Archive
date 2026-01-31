import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner imp = new Scanner(System.in);

        int n1, n2,ebob=0;
        System.out.print("N1 Sayısını Giriniz: ");
        n1 = imp.nextInt();

        System.out.print("N2 Sayısını Giriniz: ");
        n2= imp.nextInt();

        //1.Yöntem
        for(int i =1; i<=n1; i++){
            if(n1%i==0 && n2%i==0){
                ebob=i;
            }
        }
        System.out.println(ebob);
        //2.yöntem
        for(int k= n1; k>=1; k--){
            if(n1%k==0  && n2%k==0){
                ebob = k;
                System.out.println(ebob);
                break;
            }
        }

        for(int m =1; m<= (n1*n2); m++){
            if(m%n1 == 0 && m%n2 == 0){
                System.out.println(m);
                break;
            }
        }
    }
}