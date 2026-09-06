package Adarsh.com.CollectionsMethods.CardGames.Poker;

public enum Ranking {
    NONE, ONE_PAIR, TWO_PAIR, THREE_OF_A_KIND, FULL_HOUSE, FOUR_OF_A_kIND;

    @Override
    public String toString() {
        return this.name().replace('_', ' ');
    }
}
