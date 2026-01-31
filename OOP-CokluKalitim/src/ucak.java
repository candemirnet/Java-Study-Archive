public class ucak implements Ucabilir{
    private int ucakNo;
    public ucak(int ucakNo){
        this.ucakNo = ucakNo;
    }

    public void uc(){
        System.out.println(ucakNo + " ucuyor!");
    }
}
