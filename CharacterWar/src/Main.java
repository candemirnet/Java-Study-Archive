public class Main {
    public static void main(String[] args) {
        Character c1 = new Character("Adnan", 20,5);
        Character c2 = new Character("Merdo" ,10,4);

        while(c1.isAlive() && c2.isAlive()){
            c1.chaSpec();
            c2.chaSpec();
            c1.hit(c2);
            if(c2.isAlive()){
                c2.hit(c1);
            }
        }
        if(c1.isAlive()){
            System.out.println("Duelloyu " + c1.getName() +" Kazandi!");
        }else{
            System.out.println("Duelloyu " + c2.getName() + " Kazandi");
        }

    }
}