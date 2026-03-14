import srpfacadelab.*;

public class Main {

    public static void main(String[] args) {
        IGameEngine game = new SimpleGameEngine();

        RpgPlayer player1 = new RpgPlayer(game);
        RpgPlayer player2 = new RpgPlayer(game);
        ((SimpleGameEngine) game).addPlayer(player1);
        ((SimpleGameEngine) game).addPlayer(player2);

        // Use the facade as the central access point for game actions
        GameFacade facade1 = new GameFacade(game, player1);
        GameFacade facade2 = new GameFacade(game, player2);

        // Client code interacts through the facade:
        // facade1.pickUpItem(someItem);
        // facade1.useItem(someItem);
        // facade1.takeDamage(50);
        // int hp = facade1.getHealth();
    }
}
