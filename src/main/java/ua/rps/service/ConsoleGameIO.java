package ua.rps.service;

import ua.rps.interfaces.GameIO;
import ua.rps.model.*;
import java.util.Scanner;

public class ConsoleGameIO implements GameIO {
    private final Scanner scanner = new Scanner(System.in);

    public Move readMove() {
        while (true) {
            System.out.println("1 - Камінь, 2 - Ножиці, 3 - Папір");
            Move move = Move.fromInput(scanner.nextLine());
            if (move != null) {
                return move;
            }
            System.out.println("Помилка! Введіть 1, 2 або 3.");
        }
    }

    public void showMessage(String message) {
        System.out.println(message);
    }

    public void showResult(RoundResult result, GameState state) {
        if (result == RoundResult.DRAW) {
            System.out.println("Нічия! Раунд повторюється.");
        } else if (result == RoundResult.PLAYER_WIN) {
            System.out.println("Гравець переміг!");
        } else {
            System.out.println("Комп'ютер переміг!");
        }
        System.out.println("Рахунок: " + state.getPlayerScore() + ":" + state.getComputerScore());
    }
}
