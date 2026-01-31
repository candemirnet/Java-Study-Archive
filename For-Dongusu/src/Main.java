public class Main {
    public static void main(String[] args) {
        for(int sayac = 1; sayac <=10; sayac++){
            System.out.println(sayac);
        }
        int k = 1;
        while(k<=10){
            System.out.println(k);
            k++;
        }

        
    }
}

/*
----------------------------------------------------
for (durum 1; durum 2; durum 3) {
  // çalışacak kod bloğu
}
-----------------------------------------------------
For döngüsü şu şekilde işler: İlk olarak döngüde sayaç işlevi görecek bir değişken oluşturulur.
 Bu değişkenin ilk değeri [durum 1] ile belirtilen kısımda verilir.
 Bu değişken [durum 3] kısmında isteğe göre artırılır veya azaltılır.
 Döngünün hangi koşulda çalışacağı ise [durum 2] kısmında boolean bir ifadeyle belirtilir.
 */