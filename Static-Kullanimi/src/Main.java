public class Main {
    public static  void main(String[] args){
        System.out.println("Online Ogrenci: " + Student.howStudent());
        Student s1 = new Student("Ali", 220,90);
        Student s2 = new Student("ayse", 330,100);
        Student s3 = new Student("Mehmet", 340,60);
        System.out.println("Online Ogrenci: " + Student.howStudent());
        s1.exit();
        System.out.println("Online Ogrenci: " + Student.howStudent());
        int[] notlar = new int[3];
        notlar[0] = s1.point;
        notlar[1] = s2.point;
        notlar[2] = s3.point;
        System.out.println(Student.calcMean(notlar));
    }
}
