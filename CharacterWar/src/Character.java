public class Character {
    private String name;
    private int health, damage;

    public Character(String name, int health, int  damage){
        this.name = name;
        this.health= health;
        this.damage = damage;
    }

    public void hit(Character enemy){
        System.out.println(this.name + " saldiriyor!");
        enemy.hasarAl(this.damage);
    }
    public void hasarAl(int hasar){
        this.health -= hasar;
    }
    public void chaSpec(){
        System.out.println(this.name + " Hasar: " + this.getDamage() + " Saglik: " + this.getHealth());
        System.out.println();
    }

    public boolean isAlive(){
        return this.health > 0;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public int getDamage() {
        return damage;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }
}
