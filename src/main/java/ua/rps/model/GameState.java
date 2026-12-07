package ua.rps.model;

public class GameState {
    private int playerScore;
    private int computerScore;

    public int getPlayerScore() { return playerScore; }
    public int getComputerScore() { return computerScore; }
    public int getCompletedRounds() { return playerScore + computerScore; }
    public boolean isFinished() { return getCompletedRounds() == 3; }

    public void recordResult(RoundResult result) {
        if (isFinished()) return;
        if (result == RoundResult.PLAYER_WIN) playerScore++;
        if (result == RoundResult.COMPUTER_WIN) computerScore++;
    }

    public RoundResult getFinalResult() {
        if (playerScore > computerScore) return RoundResult.PLAYER_WIN;
        if (computerScore > playerScore) return RoundResult.COMPUTER_WIN;
        return RoundResult.DRAW;
    }
}
