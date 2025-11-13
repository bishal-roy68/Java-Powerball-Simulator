package edu.bishalroy.powerball;

import java.util.*;

public class PowerBallGame {
    private final Random random = new Random();

    public Ticket generateRandomTicket() {
        Set<Integer> whites = new HashSet<>();
        while (whites.size() < 5) {
            whites.add(random.nextInt(69) + 1);
        }
        int powerBall = random.nextInt(26) + 1;
        return new Ticket(new ArrayList<>(whites), powerBall);
    }

    public int calculateWinnings(Ticket ticket, Ticket winning) {
        int whiteMatches = 0;
        for (int n : ticket.getWhiteBalls()) {
            if (winning.getWhiteBalls().contains(n)) whiteMatches++;
        }
        boolean powerMatch = ticket.getPowerBall() == winning.getPowerBall();

        if (whiteMatches == 5 && powerMatch) return 100000000;
        if (whiteMatches == 5) return 1000000;
        if (whiteMatches == 4 && powerMatch) return 50000;
        if (whiteMatches == 4) return 100;
        if (whiteMatches == 3 && powerMatch) return 100;
        if (whiteMatches == 3) return 7;
        if (whiteMatches == 2 && powerMatch) return 7;
        if (whiteMatches == 1 && powerMatch) return 4;
        if (powerMatch) return 4;
        return 0;
    }
}

