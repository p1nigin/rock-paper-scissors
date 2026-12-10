package ua.rps.service;

import ua.rps.interfaces.GameIO;
import ua.rps.model.*;
import java.util.Scanner;

public class ConsoleGameIO implements GameIO {
    private final Scanner scanner;
    private int gameMode = 1;

    public ConsoleGameIO() {
        this(new Scanner(System.in));
    }

    public ConsoleGameIO(Scanner scanner) {
        this.scanner = scanner;
    }

    public int readGameMode() {
        while (true) {
            System.out.println("Оберіть режим гри:");
            System.out.println("1 - Людина проти АІ");
            System.out.println("2 - АІ проти АІ");
            String input = scanner.nextLine().trim();
            if (input.equals("1") || input.equals("2")) {
                gameMode = Integer.parseInt(input);
                return gameMode;
            }
            System.out.println("Помилка! Введіть 1 або 2.");
        }
    }

    public String getFirstPlayerName() {
        return gameMode == 2 ? "АІ 1" : "Людина";
    }

    public String getSecondPlayerName() {
        return gameMode == 2 ? "АІ 2" : "АІ";
    }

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
            System.out.println(getFirstPlayerName() + " переміг!");
        } else {
            System.out.println(getSecondPlayerName() + " переміг!");
        }
        System.out.println("Рахунок: " + state.getPlayerScore() + ":" + state.getComputerScore());
    }
}
