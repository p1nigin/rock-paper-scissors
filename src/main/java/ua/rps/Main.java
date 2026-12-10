package ua.rps;

import ua.rps.controller.GameController;
import ua.rps.interfaces.*;
import ua.rps.model.GameState;
import ua.rps.service.*;

public class Main {
    public static void main(String[] args) {
        ConsoleGameIO io = new ConsoleGameIO();
        try {
            int mode = io.readGameMode();
            Player firstPlayer;
            if (mode == 1) {
                firstPlayer = new HumanPlayer(io);
            } else {
                firstPlayer = new ComputerPlayer(new RandomMoveStrategy());
            }
            Player secondPlayer = new ComputerPlayer(new RandomMoveStrategy());
            GameRules rules = new RockPaperScissorsRules();
            GameState state = new GameState();
            GameController game = new GameController(firstPlayer, secondPlayer, rules, io, state);
            game.play();
        } catch (java.util.NoSuchElementException e) {
            io.showMessage("Гру завершено: немає введення.");
        }
    }
}
