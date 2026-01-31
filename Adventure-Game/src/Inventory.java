public class Inventory {

    private boolean water, food, firewood;
    private String wName, aName;
    private int iDamage, armor;

    Inventory(){
        this.water = false;
        this.food= false;
        this.firewood = false;
        this.iDamage = 0;
        this.armor = 0;
        this.aName = null;
        this.wName = null;
    }

    public boolean isWater() {
        return water;
    }

    public void setWater(boolean water) {
        this.water = water;
    }

    public boolean isFood() {
        return food;
    }

    public void setFood(boolean food) {
        this.food = food;
    }

    public boolean isFirewood() {
        return firewood;
    }

    public void setFirewood(boolean firewood) {
        this.firewood = firewood;
    }

    public String getwName() {
        return wName;
    }

    public void setwName(String wName) {
        this.wName = wName;
    }

    public String getaName() {
        return aName;
    }

    public void setaName(String aName) {
        this.aName = aName;
    }

    public int getiDamage() {
        return iDamage;
    }

    public void setDamage(int damage) {
        this.iDamage = damage;
    }

    public int getArmor() {
        return armor;
    }

    public void setArmor(int armor) {
        this.armor = armor;
    }
}
