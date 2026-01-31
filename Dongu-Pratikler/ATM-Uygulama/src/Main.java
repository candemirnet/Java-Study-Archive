import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
       String userName,password;
       Scanner imp = new Scanner(System.in);

        int right = 3;
        int balance = 1500;
        int select;
        while(right>0){
            System.out.print("Kullanıcı Adınız");
            userName = imp.nextLine();
            System.out.print("Parolanız");
            password= imp.nextLine();

            if(userName.equals("patika") && (password.equals("123456"))){
                System.out.println("Merhaba, CanBANK'a Hoşgeldiniz!");
                do {

                    System.out.println(
                                    "1-Para Yatırma\n" +
                                    "2-Para Çekme\n" +
                                    "3-Bakiye Sorgula\n"+
                                    "4-Çıkış Yap");
                    System.out.print("Lütfen yapmak istediğiniz işlemi seçiniz: ");
                    select = imp.nextInt();
                    if(select ==1){
                        System.out.println("Para Miktarı");
                        int price = imp.nextInt();
                        balance +=price;
                    }else if(select == 2){
                        System.out.println("Para Miktarı");
                        int price = imp.nextInt();
                        if(price> balance){
                            System.out.println("Yetersiz Bakiye");
                        }else{
                            balance -= price;
                        }
                    }else if(select == 3){
                        System.out.println("Bakiyeniz: " + balance);
                    }
                }while(select != 4);
                System.out.println("Tekrar Görüşmek Üzere");
                break;
            }else{
                right--;
                System.out.println("Hatalı Kullanıcı adı ya da şifre,Tekrar deneyiniz");
                if(right==0){
                    System.out.println("Hesabınız Bloke Olmuştur");
                }else{
                    System.out.println("Kalan Hakkınız: " + right);
                }

            }
        }



    }
}