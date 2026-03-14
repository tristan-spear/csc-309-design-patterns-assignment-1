package srpfacadelab;

public class GameFacade {

    private RpgPlayer player;
    private CombatHandler combatHandler;

    public GameFacade(IGameEngine gameEngine, RpgPlayer player) {
        this.player = player;
        this.combatHandler = new CombatHandler(gameEngine);
    }

    public boolean pickUpItem(Item item) {
        return player.pickUpItem(item);
    }

    public void useItem(Item item) {
        combatHandler.useItem(item, player);
    }

    public void takeDamage(int damage) {
        combatHandler.takeDamage(damage, player);
    }

    public int getHealth() { return player.getHealth(); }
    public void setHealth(int health) { player.setHealth(health); }

    public int getMaxHealth() { return player.getMaxHealth(); }
    public void setMaxHealth(int maxHealth) { player.setMaxHealth(maxHealth); }

    public int getArmour() { return player.getArmour(); }
}
