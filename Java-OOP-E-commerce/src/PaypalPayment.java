public class PaypalPayment extends  Payment{
    private String email;

    public PaypalPayment(double amount, String email){
        super(amount);
        this.email = email;
    }

    @Override
    public void makePayment(){
        System.out.println(amount + " Tl Paypal ile odendi. Paypal Hesabi: " + this.email);
    }
}
