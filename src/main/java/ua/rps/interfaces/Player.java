package ua.rps.interfaces;
import ua.rps.model.Move;
public interface Player {
    Move getMove();
    default void observeOpponentMove(Move move) { }
}
