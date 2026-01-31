public class Main {
    public static void main(String[] args) {
        int sayac;

        for(sayac =1; sayac <=10; sayac++ ){
            if( sayac == 5){
                System.out.println("Değer 5 Dir");
                break;
            }
            System.out.println(sayac);
        }

        int i;
        for(i = 1; i<=10; i++){
            if(i == 6){
                continue;
            }
            System.out.println(i);
        }

        int a = 1;
        while (a <= 10){
            a++;
            if(a % 2 == 0){
                continue;
            }

            System.out.println(a);
        }

        int z=0;
        for(z=1; z<=6;z++)
        {
            if(z%3==0)
                continue;
            System.out.print(z+",");
        }

    }
}