public class Main {
    public static void main(String[] args) {
            // INHERITANCE oncesi siniflar arasi iliskiler!!!!!!!!!!
            /* Siniflar arasi iliskiler
                Bagimlilik (Dependency) "uses a"
                Birlestirme (Composotion) "has a"
                Kalitim (Inheritance) "is a"
             */
        // A nin calisabilmesi icin b sinifindan b nesnesinin olmasi gerekiyor |||| BAGIMLILIK
        A a = new A();
        B b = new B();
        a.run(b);

        }
    }
