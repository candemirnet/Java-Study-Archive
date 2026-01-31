public class Main{
    public static void main(String[] args){

        //SUPER == alt sinifin ust siniftan aldigi degerler
        //Akademisyen a = new Akademisyen("Ahmet", "a.@gmail.com" , "0512312312", "Ceng", "Hoca", "Ceng 101");
        //System.out.println(a.giris());
        OgretimUyesi o = new OgretimUyesi("Mehmet", "m.@gmail.com", "12783178923", "CENG","Ogretim Uyesi", "Yaz Muh","Doc");
        //System.out.println(o.giris());
        Calisan c = new Calisan("Cenk","c.@gmail.com", "051231231");
        //System.out.println(c.giris());
        Memurlar m = new Memurlar("Veli" , "m.as@gmail.com", "0561231112", "Bilgi islem" , "Tam zamanli");


        // CALISAN<< AKADEMISYEN << Ogretim Uyesi
        /*
         Akademisyen calisanin alt sinifi, ogretim uyesi ise akademisyenin alt sinifi oldugu icin, akademisyenin calisandan aldigi
         tum degerleri ogretim uyesi alt sinifinda da tanimlayabiliyoruz.
         */

        //Calisan [] girisListesi = {a,o,m};
        //Calisan.listele(girisListesi);

        // Polymorphism

        // Calisan ca = new Akademisyen("Can", "can@gmail.com", "05123612311", "Meng",  "Hoca", "Akademik Ing");
        // System.out.println(ca.giris());

        // Akademisyen Calisanin alt sinifi oldugu icin Calisan sinifindan akademisyen nesnesi olusturabilirim
        // Ancak bu nesne Calisan gibi degil Akademisyen gibi calisir!

        // Abstraction
        /*
        Abstraction da yaptigimiz: Akademisyen sinifini abstrack class haline getirdik, Akademisyen sinifindan nesne olusturulmasi sacma oldugu icin
        bunu Ogretim uyesi ve akademisyen sinifindan yapmak cok daha mantikli
        Akademisyen sinifindaki dersegir() metodunu da ayni sekilde abstract metod haline getirdik
        Bu islem sonucunda kodun calisabilmesi icin Akademisyenin alt siniflarinda dersegir() metodunu yeniden tanimladik
        Bu islem metodun ici bos olsa bile override edilmek zorundadir!

         */
        o.derseGir();

        // Inteface







    }
}