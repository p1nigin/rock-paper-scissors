package ua.rps.service;

import ua.rps.interfaces.GameRules;
import ua.rps.model.*;

public class RockPaperScissorsRules implements GameRules {
    public boolean isDraw(Move player, Move computer) {
        return player == computer;
    }

    public RoundResult determineWinner(Move player, Move computer) {
        if (isDraw(player, computer)) return RoundResult.DRAW;

        if ((player == Move.ROCK && computer == Move.SCISSORS)
                || (player == Move.SCISSORS && computer == Move.PAPER)
                || (player == Move.PAPER && computer == Move.ROCK)) {
            return RoundResult.PLAYER_WIN;
        }
        return RoundResult.COMPUTER_WIN;
    }
}
