package Adarsh.com.CollectionsMethods.CardGames;

import Adarsh.com.CollectionsMethods.CardGames.Poker.PokerGame;

public class GameController {

    public static void main(String[] args) {

        PokerGame fiveCardDraw = new PokerGame(8, 5);
        fiveCardDraw.startPlay();


    }
}
