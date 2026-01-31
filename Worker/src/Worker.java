public class Worker {
    protected String name, lastName;
    protected int id;
    protected int maas;

    public Worker(String name, String lastName, int id, int maas) {
        this.name = name;
        this.lastName = lastName;
        this.id = id;
        this.maas = maas;
    }

    public void neIsYapiyor(){
        System.out.println("Calsanlar");
    }
    public void calis(){
        System.out.println("workerdaki calisti");
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getMaas() {
        return maas;
    }

    public void setMaas(int maas) {
        this.maas = maas;
    }
}

