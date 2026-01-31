public abstract class Kisi {
    private String isim;
    private int age;

    public Kisi(String isim, int age){
        this.age = age;
        this.isim = isim;
    }

    abstract  void bilgiGoster();

    public String getIsim() {
        return isim;
    }

    public void setIsim(String isim) {
        this.isim = isim;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
