package ua.rps.interfaces;
import ua.rps.model.*;
public interface GameIO {
    Move readMove();
    void showMessage(String message);
    void showResult(RoundResult result, GameState state);
    default String getFirstPlayerName() { return "Гравець"; }
    default String getSecondPlayerName() { return "Комп'ютер"; }
}
