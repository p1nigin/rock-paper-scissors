package ua.rps;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import ua.rps.controller.GameController;
import ua.rps.model.*;
import ua.rps.service.*;
import java.util.Scanner;

class GameModeTest {
    @Test
    void humanAgainstAI() {
        ConsoleGameIO io = new ConsoleGameIO(new Scanner("invalid\n1\n1\n1\n1\n"));
        assertEquals(1, io.readGameMode());
        assertEquals("Людина", io.getFirstPlayerName());
        GameState state = new GameState();
        new GameController(new HumanPlayer(io), new ComputerPlayer(() -> Move.SCISSORS),
                new RockPaperScissorsRules(), io, state).play();
        assertEquals(3, state.getPlayerScore());
        assertTrue(state.isFinished());
    }

    @Test
    void aiAgainstAIWithoutManualMoves() {
        ConsoleGameIO io = new ConsoleGameIO(new Scanner("2\n"));
        assertEquals(2, io.readGameMode());
        assertEquals("АІ 1", io.getFirstPlayerName());
        assertEquals("АІ 2", io.getSecondPlayerName());
        GameState state = new GameState();
        new GameController(new ComputerPlayer(() -> Move.ROCK),
                new ComputerPlayer(() -> Move.PAPER), new RockPaperScissorsRules(), io, state).play();
        assertEquals(3, state.getComputerScore());
        assertTrue(state.isFinished());
    }
}
