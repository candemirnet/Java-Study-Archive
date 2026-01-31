public class Main {
    public static void main(String[] args) {
        int i=0,sayiyiBuldunMu=0;

        /*for(int i = 1; i<10; i++){
            if(i ==4){
                sayiyiBuldunMu = i;
                break;
            }

        }

         */

        while(i<=10){
            if(i==4){
                sayiyiBuldunMu=i;
                break;
            }
            i++;
        }
        System.out.println(sayiyiBuldunMu);
    }
}