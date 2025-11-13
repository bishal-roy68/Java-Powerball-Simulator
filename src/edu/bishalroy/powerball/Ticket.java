package edu.bishalroy.powerball;
import java.util.*;

public class Ticket {
    private List<Integer> whiteBalls;
    private final int powerBall;

    public Ticket(List<Integer> whiteBalls, int powerBall) {
        if (!isValid(whiteBalls, powerBall)) {
            throw new IllegalArgumentException("Invalid ticket numbers");
        }
        this.whiteBalls = new ArrayList<>(whiteBalls);
        Collections.sort(this.whiteBalls);
        this.powerBall = powerBall;
    }

    public List<Integer> getWhiteBalls() { return whiteBalls; }
    public int getPowerBall() { return powerBall; }

    public static boolean isValid(List<Integer> whiteBalls, int powerBall) {
        if (whiteBalls.size() != 5 || new HashSet<>(whiteBalls).size() != 5) return false;
        for (int n : whiteBalls) {
            if (n < 1 || n > 69) return false;
        }
        return powerBall >= 1 && powerBall <= 26;
    }
}

