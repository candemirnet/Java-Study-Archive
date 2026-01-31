public class Main {
    public static void main(String[] args) {
        int a = 5, b = 1;
        System.out.println(a+b); //Toplama
        System.out.println(a-b); //çıkarma
        System.out.println(a*b); //çarpma
        System.out.println(a/b); //Bölme
        System.out.println(a%b); //MOD alma
        System.out.println(a++); //1 arttırma
        System.out.println(a--); //1 eksiltme

        // ATAMA OPERATÖRÜ
        int x = 4; //sağındakiler solundakilere atanır.
        int x1 = 2;
        x1 += x; // sağındaki işlemi solundaki değerle toplayıp sola atar
        x1 -= x; // sağındaki işlemi solundaki değerle çıkarır sola atar
        x1 /= x; // sağındaki işlemi solundaki değerle bölüp sola atar
        x1 *= x; // sağındaki işlemi solundaki değerle çarpıp sola atar
        x1 %= x; // sağındaki işlemi solundaki değerle modunu sola atar

        // KARŞILAŞTIRMA OPERATORLERİ

        /*
        Eşittir : a == b
        Eşit Değil: a != b
        Büyüktür : a > b
        Küçüktür: a < b
        Büyük Eşittir: a >= b
        Küçük Eşittir a < b
         */
        int  x2 = 5, x3 = 4;
        boolean sonuc = x2 == x3;
        System.out.println(sonuc);
        sonuc = x2 != x3;
        System.out.println(sonuc);
        sonuc = x2 > x3;
        System.out.println(sonuc);

        //MANTIKSAL OPERATORLER
        /*
        Nesnelerin veya ifadelerin mantıksal değerlerini yansıtır.

        VE: a && b
        Veya: a || b
        değil: !(a&&b)
         */
        int a1 = 5, b1 = 6, c = 5;
        boolean kosul1 = a1 == c;
        boolean kosul2 = a1 >= b1;
        boolean sonuc1 = kosul1 && kosul2;
        System.out.println(sonuc1); // ve de 2 koşulda true olmadığından dolayı false döner.
        boolean sonuc2 = kosul1 || kosul2;
        System.out.println(sonuc2); // veya da 1 koşulun doğru olması true dönmesi için yeterlidir.

        boolean sonuc3 = !((a1 == c) || (a1 >=b1));
        System.out.println(sonuc3);

        // Koşul Operatorleri
         int a2 = 5 , b2 = 4, c2=3;
         boolean kosul11 = a ==c;
         boolean kosul12 = a>=b;
         boolean sonuc4 = kosul11 || kosul12;

         String str = (sonuc4) ? "Doğru" : "Değil";
         System.out.println(str);

         int m = -12, n = -5;
         m %= n;
         System.out.println(m);

         byte b5 = 0;
         int a66 = b++;
         System.out.println(a66);

    }
}