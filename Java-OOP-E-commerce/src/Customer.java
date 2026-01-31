public class Customer {
    private String name, eMail;


    public Customer(String name, String eMail){
        this.name = name;
        this.eMail = eMail;
    }

    public void custometInfo(){
        System.out.println("Musteri Adi: " + this.name);
        System.out.println("Musteri Email: " + this.eMail);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String geteMail() {
        return eMail;
    }

    public void seteMail(String eMail) {
        this.eMail = eMail;
    }
}
