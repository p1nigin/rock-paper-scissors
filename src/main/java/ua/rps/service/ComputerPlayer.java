package ua.rps.service;
import ua.rps.interfaces.*;
import ua.rps.model.Move;
public final class ComputerPlayer implements Player {
    private final MoveStrategy strategy;
    public ComputerPlayer(MoveStrategy strategy) { this.strategy = strategy; }
    public Move getMove() { return strategy.chooseMove(); }
    public void observeOpponentMove(Move move) { strategy.observeOpponentMove(move); }
}
