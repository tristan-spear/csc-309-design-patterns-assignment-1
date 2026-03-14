package srpfacadelab;

import java.util.List;

public class CombatHandler {

    private IGameEngine gameEngine;

    public CombatHandler(IGameEngine gameEngine) {
        this.gameEngine = gameEngine;
    }

    public void takeDamage(int damage, RpgPlayer player) {
        // Players carrying under half inventory capacity take 25% less damage
        if (player.getInventory().getTotalWeight() < player.getInventory().getCarryingCapacity() * 0.5) {
            damage = (int)(damage * 0.75);
        }

        if (damage < player.getArmour()) {
            gameEngine.playSpecialEffect("parry");
        }

        int damageToDeal = damage - player.getArmour();
        player.setHealth(player.getHealth() - damageToDeal);

        gameEngine.playSpecialEffect("lots_of_gore");
    }

    public void useItem(Item item, RpgPlayer player) {
        if (item.getName().equals("Stink Bomb")) {
            List<IEnemy> enemies = gameEngine.getEnemiesNear(player);

            for (IEnemy enemy : enemies) {
                enemy.takeDamage(100);
            }
        }
    }
}
