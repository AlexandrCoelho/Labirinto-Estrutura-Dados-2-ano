package domain.creature;

/**
 * Represents a creature (Pokemon-like entity) in the game.
 */
public class Creature {
    private final String name;
    private int health;
    private int maxHealth;
    private int attackPower;

    public Creature(String name, int maxHealth, int attackPower) {
        this.name = name;
        this.maxHealth = maxHealth;
        this.health = maxHealth;
        this.attackPower = attackPower;
    }

    public String getName() {
        return name;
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

    public boolean isFainted() {
        return health <= 0;
    }

    public void takeDamage(int damage) {
        this.health -= damage;
        if (this.health < 0) {
            this.health = 0;
        }
    }

    public void heal(int amount) {
        this.health += amount;
        if (this.health > maxHealth) {
            this.health = maxHealth;
        }
    }

    @Override
    public String toString() {
        return name + " (HP: " + health + "/" + maxHealth + ", ATK: " + attackPower + ")";
    }
}
