package ua.rps.service;
import ua.rps.interfaces.*;
import ua.rps.model.Move;
public final class HumanPlayer implements Player {
    private final GameIO io;
    public HumanPlayer(GameIO io) { this.io = io; }
    public Move getMove() { return io.readMove(); }
}
