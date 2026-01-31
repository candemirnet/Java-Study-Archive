public class Araba implements MotorluTasit{
    private double speed;
    public Araba(double speed){
        this.speed = speed;
    }
    public void hizlan(){
        int gaz =10;
        setSpeed(getSpeed() + gaz);
        System.out.println("Araba hizlaniyor: " + getSpeed());
    }

    public double getSpeed() {
        return speed;
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }
}
