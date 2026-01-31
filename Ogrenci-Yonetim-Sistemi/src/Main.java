
public class Main {
    public static void main(String[] args) {
        Ogrenci o1 = new Ogrenci("Can Demir", 1);
        Ders mat = new Ders("Matematik" , "Dr. Ali" , 3);
        Ders turk = new Ders("Turkce" , "Fikret donmus", 1);

        o1.dersEkle(mat);
        o1.dersEkle(turk);
        o1.ogrenciBilgi();
    }
}