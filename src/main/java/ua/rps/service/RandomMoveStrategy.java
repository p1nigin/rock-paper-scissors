package ua.rps.service;

import ua.rps.interfaces.MoveStrategy;
import ua.rps.model.Move;
import java.util.Random;

public class RandomMoveStrategy implements MoveStrategy {
    private final Random random = new Random();

    public Move chooseMove() {
        return Move.values()[random.nextInt(3)];
    }
}
