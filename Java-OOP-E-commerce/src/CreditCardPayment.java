public class CreditCardPayment extends Payment{
    private String cardNumber;

    public CreditCardPayment(double amount, String cardNumber){
        super(amount);
        this.cardNumber = cardNumber;
    }

    @Override
    public void makePayment(){
        System.out.println(amount + " Tl kredi karti ile odendi. Kart Numarasi: " + this.cardNumber);

    }
}
