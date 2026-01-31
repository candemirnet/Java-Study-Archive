public class deneme {
    public static void main(String[] args) {
        byte vByte = 100; // Byte Max 127 min -128 değer aralığında
        System.out.println(vByte);

        short cShort = 1000; // Short max 32767 min -32768 değer aralığında
        System.out.println(cShort);

        int cInt = 52455458; // max 2,147,483,647 min -2,147,483,648 aralığında
        System.out.println(cInt);

        long vLong = 879879894; // çok büyük değer aralığı var her zaman kullanılmaz
        System.out.println(vLong);
    }
}
