package ua.rps.interfaces;
import ua.rps.model.*;
public interface MoveStrategy {
    Move chooseMove();
    default void observeOpponentMove(Move move) { }
}
