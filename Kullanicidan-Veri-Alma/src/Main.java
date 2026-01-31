import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int a;
        Scanner input = new Scanner(System.in);
        System.out.print("A sayısını giriniz");
        a = input.nextInt();
        System.out.println(a);

        System.out.println("Virgüllü Gir");
        double b = input.nextDouble();
        System.out.println(b);

        /*
        nextBoolean(): Boolean değerler için
        nextByte(): Byte değerler için
        nextDouble(): Double değerler için
        nextFloat(): Float değerler için
        nextInt(): Int değerler için
        nextLine(): String değerler için
        nextLong(): long değerler için
        nextShort(): short değerler için
        */
    }
}