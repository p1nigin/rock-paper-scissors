package ua.rps.controller;

import ua.rps.interfaces.*;
import ua.rps.model.*;

public class GameController {
    private final Player firstPlayer;
    private final Player secondPlayer;
    private final GameRules rules;
    private final GameIO io;
    private final GameState state;

    public GameController(Player firstPlayer, Player secondPlayer, GameRules rules,
                          GameIO io, GameState state) {
        this.firstPlayer = firstPlayer;
        this.secondPlayer = secondPlayer;
        this.rules = rules;
        this.io = io;
        this.state = state;
    }

    public void play() {
        io.showMessage("Гра: Камінь, ножиці, папір");
        while (!state.isFinished()) {
            io.showMessage("Раунд " + (state.getCompletedRounds() + 1));
            Move firstMove = firstPlayer.getMove();
            Move secondMove = secondPlayer.getMove();
            firstPlayer.observeOpponentMove(secondMove);
            secondPlayer.observeOpponentMove(firstMove);

            io.showMessage(io.getFirstPlayerName() + ": " + firstMove);
            io.showMessage(io.getSecondPlayerName() + ": " + secondMove);
            RoundResult result = rules.determineWinner(firstMove, secondMove);
            state.recordResult(result);
            io.showResult(result, state);
        }
        io.showMessage("Фінальний результат:");
        io.showResult(state.getFinalResult(), state);
    }
}
