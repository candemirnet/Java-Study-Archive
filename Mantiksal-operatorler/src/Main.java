public class Main{
    public static void main(String[] args){
        int a = 10, b =20, c = 5;
        boolean kosul1 = a < b;
        boolean kosul2 =(a < c);
        boolean sonuc = kosul1 && kosul2;
        boolean sonuc2 = kosul1 || kosul2;
        System.out.println(sonuc + " " + sonuc2);

        /*
        Soru İşareti Operaörü
         */
        int x = 20, y =10, z;
        z = (x == y) ? 2 : 3;
        System.out.println(z);

        String k1, k2 , k3;
        k1 = (x > y) ? "evet büyük":"hayır küçük";
        k2 = (x < y) ? "evet küçük" : "hayır büyük";
        k3 = (x == y) ? "evet eşit" : "Hayır eşit değil";

        System.out.println(k1 + " " +k2 + " " + k3);

        boolean am = true, bm = false;
        System.out.println((am && bm) || (am || bm));

    }
}