package ua.rps.model;

public enum Move {
    ROCK("Камінь"), PAPER("Папір"), SCISSORS("Ножиці");

    private final String name;

    Move(String name) {
        this.name = name;
    }

    public static Move fromInput(String input) {
        switch (input.trim()) {
            case "1": return ROCK;
            case "2": return SCISSORS;
            case "3": return PAPER;
            default: return null;
        }
    }

    public String toString() {
        return name;
    }
}
