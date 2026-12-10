package ua.rps.service;

import ua.rps.interfaces.MoveStrategy;
import ua.rps.model.Move;

public class WinningMoveStrategy implements MoveStrategy {
    private Move previous;
    private final MoveStrategy random = new RandomMoveStrategy();

    public void observeOpponentMove(Move move) {
        previous = move;
    }

    public Move chooseMove() {
        if (previous == null) return random.chooseMove();
        if (previous == Move.ROCK) return Move.PAPER;
        if (previous == Move.PAPER) return Move.SCISSORS;
        return Move.ROCK;
    }
}
