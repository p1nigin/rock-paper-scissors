package ua.rps;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import ua.rps.model.*;
import ua.rps.service.RockPaperScissorsRules;

class GameLogicTest {
    private final RockPaperScissorsRules rules = new RockPaperScissorsRules();

    @Test
    void playerWins() {
        assertEquals(RoundResult.PLAYER_WIN, rules.determineWinner(Move.ROCK, Move.SCISSORS));
        assertEquals(RoundResult.PLAYER_WIN, rules.determineWinner(Move.SCISSORS, Move.PAPER));
        assertEquals(RoundResult.PLAYER_WIN, rules.determineWinner(Move.PAPER, Move.ROCK));
    }

    @Test
    void computerWins() {
        assertEquals(RoundResult.COMPUTER_WIN, rules.determineWinner(Move.SCISSORS, Move.ROCK));
        assertEquals(RoundResult.COMPUTER_WIN, rules.determineWinner(Move.PAPER, Move.SCISSORS));
        assertEquals(RoundResult.COMPUTER_WIN, rules.determineWinner(Move.ROCK, Move.PAPER));
    }

    @Test
    void drawDoesNotCount() {
        GameState state = new GameState();
        for (Move move : Move.values()) {
            assertTrue(rules.isDraw(move, move));
            state.recordResult(rules.determineWinner(move, move));
        }
        assertEquals(0, state.getCompletedRounds());
        assertEquals(0, state.getPlayerScore());
        assertEquals(0, state.getComputerScore());
        assertFalse(state.isFinished());
    }

    @Test
    void threeRounds() {
        GameState state = new GameState();
        state.recordResult(RoundResult.PLAYER_WIN);
        state.recordResult(RoundResult.COMPUTER_WIN);
        assertFalse(state.isFinished());
        state.recordResult(RoundResult.PLAYER_WIN);
        assertTrue(state.isFinished());
        assertEquals(2, state.getPlayerScore());
        assertEquals(1, state.getComputerScore());
        assertEquals(RoundResult.PLAYER_WIN, state.getFinalResult());
    }

    @Test
    void inputValidation() {
        assertEquals(Move.ROCK, Move.fromInput("1"));
        assertEquals(Move.SCISSORS, Move.fromInput("2"));
        assertEquals(Move.PAPER, Move.fromInput("3"));
        assertNull(Move.fromInput("5"));
        assertNull(Move.fromInput("abc"));
    }
}
