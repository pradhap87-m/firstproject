import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Player {
    private String name = "Hero";
    private final int maxHealth = 100;
    private int health = 100;
    private int attackPower = 20;
    private final List<String> inventory = new ArrayList<>();

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getHealth() {
        return health;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public int getAttackPower() {
        return attackPower;
    }

    public void increaseAttack(int amount) {
        attackPower += amount;
    }

    public void takeDamage(int amount) {
        health = Math.max(0, health - amount);
    }

    public void heal(int amount) {
        health = Math.min(maxHealth, health + amount);
    }

    public boolean isAlive() {
        return health > 0;
    }

    public void addItem(String item) {
        inventory.add(item);
    }

    public boolean hasItem(String item) {
        return inventory.contains(item);
    }

    public List<String> getInventory() {
        return Collections.unmodifiableList(inventory);
    }
}
