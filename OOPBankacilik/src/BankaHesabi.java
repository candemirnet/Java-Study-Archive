import java.util.Scanner;

public class BankaHesabi {
    private String name;
    private double bakiye;
    Scanner scan = new Scanner(System.in);

    public BankaHesabi(String name, double bakiye) {
        this.name = name;
        this.bakiye = bakiye;
    }

    public void menu(){
        boolean devam = true;
        while(devam){
            System.out.println("Banka Ekranina Hosgeldiniz!");
            System.out.println("1- Para Cek");
            System.out.println("2- Para Yatir");
            System.out.println("3- Hesap Bilgisi Goruntule");
            System.out.println("4- Cikis Yap");
            System.out.print("Yapmak Istediginiz Islemi Seciniz: ");
            int selIs = scan.nextInt();
            switch (selIs){
                case 1:
                    paraCek();
                    break;
                case 2:
                    paraYatir();
                    break;
                case 3:
                    System.out.println("Hesap Sahibi Adi: " + getName());
                    System.out.println("Hesap Bakiye: "  + getBakiye());
                    break;
                case 4:
                    System.out.println("Cikis Yapiliyor");
                    devam = false;
                    break;
            }
        }

    }

    public void paraCek(){
        System.out.println("Bakiyeniz: "  + getBakiye());
        System.out.print("Ne kadar Para Cekeceksiniz: ");
        int paraMiktar = scan.nextInt();

        if(paraMiktar<=getBakiye()){
            setBakiye(getBakiye() - paraMiktar);
            System.out.println(paraMiktar + " Tl para Cektiniz. Guncel Bakiye: " + getBakiye());
        }else{
            System.out.println("Bakiye Yetersiz!");
        }

    }

    public void paraYatir(){
        System.out.println("Bakiyeniz: " + getBakiye());
        System.out.print("Yatiracaginiz Tutari Giriniz: ");
        int paraMiktar = scan.nextInt();
        setBakiye(getBakiye() + paraMiktar);
        System.out.println(paraMiktar + " Tl para yatirdiniz. Guncel bakiye: " + getBakiye());
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBakiye() {
        return bakiye;
    }

    public void setBakiye(double bakiye) {
        this.bakiye = bakiye;
    }
}
