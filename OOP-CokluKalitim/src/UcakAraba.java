public class UcakAraba implements MotorluTasit, Ucabilir{

    private String ucanAraba;

    public void hizlan(){
        System.out.println(ucanAraba + " hizlaniyor");
    }
    public void uc(){
        System.out.println(ucanAraba + " ucuyor!");
    }
}
