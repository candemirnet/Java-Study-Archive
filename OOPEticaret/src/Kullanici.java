public abstract class Kullanici {
    private String isim;
    private String email;

    public Kullanici(String isim, String email){
        this.email = email;
        this.isim = isim;
    }

    abstract void alisverisYap();

    public String getIsim() {
        return isim;
    }

    public void setIsim(String isim) {
        this.isim = isim;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
