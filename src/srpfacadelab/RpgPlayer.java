package srpfacadelab;

public class RpgPlayer {

    private final IGameEngine gameEngine;

    private int health;
    private int maxHealth;
    private int armour;

    private Inventory inventory;

    public RpgPlayer(IGameEngine gameEngine) {
        this.gameEngine = gameEngine;
        inventory = new Inventory();
    }

    public boolean pickUpItem(Item item) {
        if (!inventory.canCarry(item))
            return false;

        if (item.isUnique() && inventory.hasItem(item))
            return false;

        // Consumable healing items don't go in inventory
        if (item.getHeal() > 0) {
            health += item.getHeal();

            if (health > maxHealth)
                health = maxHealth;

            if (item.getHeal() > 500) {
                gameEngine.playSpecialEffect("green_swirly");
            }

            return true;
        }

        if (item.isRare() && item.isUnique())
            gameEngine.playSpecialEffect("blue_swirly");

        if (item.isRare())
            gameEngine.playSpecialEffect("cool_swirly_particles");

        inventory.addItem(item);
        armour = inventory.calculateTotalArmour();

        return true;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public int getHealth() { return health; }
    public void setHealth(int health) { this.health = health; }

    public int getMaxHealth() { return maxHealth; }
    public void setMaxHealth(int maxHealth) { this.maxHealth = maxHealth; }

    public int getArmour() { return armour; }
    public void setArmour(int armour) { this.armour = armour; }
}
