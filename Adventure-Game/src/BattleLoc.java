public abstract class BattleLoc extends  Location{
     protected Obstacle obstacle;
     protected String award;

    BattleLoc(Player player, String name, Obstacle obstacle, String  award){
        super(player);
        this.obstacle = obstacle;
        this.name = name;
        this.award = award;

    }
    public boolean getLocation(){
        int obsCount = obstacle.Count();
        System.out.println("Suan Buradasiniz: " + this.getName());
        System.out.println("Dikkatli olun! Burada " + obsCount + " tane " + obstacle.getName() + " yasiyor!");
        System.out.print("<S>avas veya <K>ac: ");
        String selCase = scan.nextLine();
        selCase = selCase.toUpperCase();
        if(selCase.equals("S")){
            if(combat(obsCount)){
                System.out.println(this.getName() +" Bolgesindeki Tum Dusmanlari Temizlediniz!");
                if(this.award.equals("Food") && player.getInv().isFood() == false){
                    System.out.println(this.award + " Kazandiniz!");
                    player.getInv().setFood(true);
                }else if(this.award.equals("Water") && player.getInv().isWater() == false){
                    System.out.println(this.award + " Kazandiniz!");
                    player.getInv().setWater(true);
                }else if(this.award.equals("Firewood") && player.getInv().isFirewood() == false){
                    System.out.println(this.award + " Kazandiniz!");
                    player.getInv().setFirewood(true);
                }
                return true;
            }
            if(player.getHealthy() <= 0) {
                System.out.println("Oldunuz!");
                return false;
            }

        }else{
            System.out.println(this.name + " adli bolgeden Ciktiniz!");
        }
        return true;
    }

    public boolean combat(int obsCount){
        for(int i = 0; i < obsCount; i ++){
            int defObsHealth = obstacle.getHealth();
            playerStat();
            enemyStat();
            while(player.getHealthy() > 0 && obstacle.getHealth() > 0){
                System.out.print("<V>ur veya <K>ac: ");
                String selCase = scan.nextLine();
                selCase = selCase.toUpperCase();
                if(selCase.equals("V")){
                    System.out.println("Siz Vurdunuz! ");
                    obstacle.setHealth(obstacle.getHealth() - player.getTotalDamage());
                    afterHit();
                    if(obstacle.getHealth() > 0 ){
                        System.out.println();
                        System.out.println(obstacle.getName() +" Size Vurdu");
                        player.setHealthy(player.getHealthy() - (obstacle.getDamage() - player.getInv().getArmor()));
                        afterHit();
                    }

                }else {
                    System.out.println("Savas Meydanindan Ciktiniz!");
                    return false;
                }

            }
            if(obstacle.getHealth() <= 0 && player.getHealthy()>0){
                System.out.println("Dusmani Yendiniz!");
                player.setMoney(player.getMoney() + obstacle.getAward());
                System.out.println("Guncel Paraniz: " + player.getMoney());
                obstacle.setHealth(defObsHealth);
            }else{
                return  false;
            }
            System.out.println("-----------------------------------");
        }
        return true;
    }

    public void playerStat(){
        System.out.println("Oyuncu Degerleri\n-------------- ");
        System.out.println("Can: " + player.getHealthy());
        System.out.println("Hasar: " + player.getTotalDamage());
        System.out.println("Para: " + player.getMoney());
        if(player.getInv().getiDamage() >0){
            System.out.println("Silah: " + player.getInv().getwName());
        }
        if(player.getInv().getArmor()>0){
            System.out.println("Zirh: " + player.getInv().getaName());
        }
        System.out.println();
    }

    public void enemyStat(){
        System.out.println(obstacle.getName() + " Degerleri\n--------------");
        System.out.println("Can: " + obstacle.getHealth());
        System.out.println("Hasar: " + obstacle.getDamage());
        System.out.println("Odul: " + obstacle.getAward());
    }
    public void afterHit(){
        System.out.println("Oyuncu Cani: " + player.getHealthy());
        System.out.println(obstacle.getName()+ " Cani: " + obstacle.getHealth());
        System.out.println();
    }
}
