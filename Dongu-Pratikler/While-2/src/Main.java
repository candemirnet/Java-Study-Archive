public class Main {
    public static void main(String[] args) {
        int i =1,toplam=0 ;
        /*
        while(i<=10){
            System.out.println(i);
            i++;
        }

         */

        /*
        while(i <=10){
            if(i %2 ==0){
                System.out.println(i);
            }
            i++;
        }
         */

        /*
        while(i<10){
            if(i %2 ==0){
                toplam +=i;
            }
            i++;
        }
        System.out.println(toplam);
         */

        while (i<=10){
            if(i % 2 ==1){
                System.out.println(i);
            }else{
                System.out.println("Can");
            }
            i++;
        }
    }
}