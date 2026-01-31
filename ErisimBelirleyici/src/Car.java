public class Car {
    private int enginePower, model;
    int speed;
    protected  String color;
    // private sadece bu kod blokalri arasinda ulasilir.
    // protected bu package ve bu sinifa ait alt siniflarda kullanilir
    Car(){
        this.model = 2020;
        this.enginePower = 300;
        this.speed = 240;
        this.color = "Red";
    }
    public void print(){
        System.out.println(model);
    }
}
