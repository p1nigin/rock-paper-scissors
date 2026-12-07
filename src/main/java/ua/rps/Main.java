package ua.rps;

import ua.rps.controller.GameController;
import ua.rps.interfaces.*;
import ua.rps.model.GameState;
import ua.rps.service.*;

public class Main {
    public static void main(String[] args) {
        GameIO io = new ConsoleGameIO();
        Player human = new HumanPlayer(io);
        Player computer = new ComputerPlayer(new RandomMoveStrategy());
        GameRules rules = new RockPaperScissorsRules();
        GameState state = new GameState();

        GameController game = new GameController(human, computer, rules, io, state);
        try {
            game.play();
        } catch (java.util.NoSuchElementException e) {
            io.showMessage("Гру завершено: немає введення.");
        }
    }
}
