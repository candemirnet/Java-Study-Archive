import java.util.Scanner;

public class Game {
    Player player;
    Location location;
    Scanner scan = new Scanner(System.in);

    public void login(){
        Scanner scan = new Scanner(System.in);
        System.out.println("Macera Oyununa Hos Geldiniz!");
        System.out.print("Oyuna Baslamadan Once Isminizi Giriniz: ");
        String playerName = scan.nextLine();
        player = new Player(playerName);
        player.selectCha();
        start();
    }

    public void start(){
        while(true){
            System.out.println();
            System.out.println("===========================================");
            System.out.println();
            System.out.println("Eylem Gerceklestirmek Icin Lutfen Bir Yer Seciniz: ");
            System.out.println("1. Guvenli Ev --> Size Ait guvenli bir mekan, dusman yok");
            System.out.println("2. Magara --> Karsiniza zombi cikabilir");
            System.out.println("3. Orman --> Karsiniza vampir cikabilir");
            System.out.println("4. Nehir --> Karsiniza ayi cikabilir");
            System.out.println("5. Magaza --> Silah veya Zirh alabilirsiniz");
            System.out.print("Gitmek istediginiz Yer: ");
            int selLoc = scan.nextInt();
            while(selLoc <1 || selLoc >5){
                System.out.print("Gecerli Bir harita secimi yapiniz: ");
                selLoc = scan.nextInt();
            }
            switch(selLoc){
                case 1:
                    location = new SafeHouse(player);
                    break;
                case 2:
                    location = new Cave(player);
                    break;
                case 3:
                    location = new Forest(player);
                    break;
                case 4:
                    location = new River(player);
                    break;
                case 5:
                    location = new ToolStore(player);
                    break;

            }
            if(location.getClass().getName().equals("SafeHouse")){
                if(player.getInv().isFood() && player.getInv().isWater() && player.getInv().isFirewood()){
                    System.out.println("Tebrikler Oyunuz Kazandiniz!");
                    break;
                }
            }
            if(!location.getLocation()){
                System.out.println("Oyun Bitti!");
                break;
            }

        }


    }
}
