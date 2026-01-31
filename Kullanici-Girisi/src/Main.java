import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        String username,password,changepassword,newpassword;

        Scanner imp = new Scanner(System.in);

        System.out.print("Kullanıcı Adınız: ");
        username = imp.nextLine();

        System.out.print("Şifreniz: ");
        password = imp.nextLine();


        if(username.equals("patika") && password.equals("java123")){
            System.out.println("Giriş Yaptınız !");
        }else{
            System.out.println("Bilgileriniz Yanlış.");
            System.out.print("Şifrenizi Sıfırlamak İster misiniz?(Evet veya Hayır şeklinde cevaplayın)");
            changepassword = imp.nextLine();

            if(changepassword.equals("Evet")){
                System.out.print("Yeni Şifrenizi Giriniz: ");
                newpassword = imp.nextLine();

                if(newpassword.equals("java123")){
                    System.out.print("Şifre oluşturulamadı, lütfen başka şifre giriniz");
                }else{
                    System.out.println("Şifre Oluşturuldu");
                }

            }else{
                System.out.println("Tekrar Deneyiniz.");
            }
        }
    }
}