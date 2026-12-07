package ua.rps.controller;

import ua.rps.interfaces.*;
import ua.rps.model.*;

public class GameController {
    private final Player human;
    private final Player computer;
    private final GameRules rules;
    private final GameIO io;
    private final GameState state;

    public GameController(Player human, Player computer, GameRules rules,
                          GameIO io, GameState state) {
        this.human = human;
        this.computer = computer;
        this.rules = rules;
        this.io = io;
        this.state = state;
    }

    public void play() {
        io.showMessage("Гра: Камінь, ножиці, папір");
        while (!state.isFinished()) {
            io.showMessage("Раунд " + (state.getCompletedRounds() + 1));
            Move playerMove = human.getMove();
            Move computerMove = computer.getMove();
            computer.observeOpponentMove(playerMove);

            io.showMessage("Гравець: " + playerMove);
            io.showMessage("Комп'ютер: " + computerMove);
            RoundResult result = rules.determineWinner(playerMove, computerMove);
            state.recordResult(result);
            io.showResult(result, state);
        }
        io.showMessage("Фінальний результат:");
        io.showResult(state.getFinalResult(), state);
    }
}
