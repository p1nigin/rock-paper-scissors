package ua.rps.interfaces;
import ua.rps.model.*;
public interface GameRules {
    RoundResult determineWinner(Move player, Move computer);
    boolean isDraw(Move player, Move computer);
}
