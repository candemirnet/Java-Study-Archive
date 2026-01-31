import java.util.Scanner;

interface AdvancedArithmetic{
    int divisor_sum(int n);
}
class MyCalculator implements AdvancedArithmetic{
    @Override
   public int divisor_sum(int n){
        int total=0;
        for(int i =1; i<=n; i++){
            if(n%i == 0){
                total+= i;
            }
        }
        return total;

    }



}

/*
Bir Java arayüzü yalnızca yöntem imzaları ve alanları içerebilir. Arayüz, polimorfizm elde etmek için kullanılabilir. Bu problemde, arayüzler üzerindeki bilginizi uygulayacaksınız.

Size, int divisor_sum(int n) yöntem imzası içeren AdvancedArithmetic adlı bir arayüz verilir. Arayüzü uygulayan MyCalculator adlı bir sınıf yazmanız gerekir.

divisorSum fonksiyonu yalnızca bir tam sayıyı girdi olarak alır ve tüm bölenlerinin toplamını döndürür. Örneğin 6'nın bölenleri 1, 2, 3 ve 6'dır, bu nedenle divisor_sum 12 döndürmelidir.
n'nin değeri en fazla 1000 olacaktır.

Editördeki kısmen tamamlanmış kodu okuyun ve tamamlayın. Yalnızca MyCalculator sınıfını yazmanız yeterlidir. Sınıfınız herkese açık olmamalıdır.
 */
//Write your code here

class Solution{
    public static void main(String []args){
        MyCalculator my_calculator = new MyCalculator();
        System.out.print("I implemented: ");
        ImplementedInterfaceNames(my_calculator);
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.print(my_calculator.divisor_sum(n) + "\n");
        sc.close();
    }
    /*
     *  ImplementedInterfaceNames method takes an object and prints the name of the interfaces it implemented
     */
    static void ImplementedInterfaceNames(Object o){
        Class[] theInterfaces = o.getClass().getInterfaces();
        for (int i = 0; i < theInterfaces.length; i++){
            String interfaceName = theInterfaces[i].getName();
            System.out.println(interfaceName);
        }
    }
}