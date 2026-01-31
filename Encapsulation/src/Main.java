public class Main {
    public static void main(String[] args) {
        // Encapsulation (Kapsulleme)
        // Inheritance(Kalitim)
        // Polymorphism (Cok bicimlilik)
        // Abstraction (Soyutlama)

        Book b1 = new Book("Harry Potter" , 400, "rowling", "Kodlama Vakti");
        b1.setNumberOfPage(500);
        System.out.println(b1.getNumberOfPage());
    }
}