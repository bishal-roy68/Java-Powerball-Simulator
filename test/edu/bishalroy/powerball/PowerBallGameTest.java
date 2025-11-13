package edu.bishalroy.powerball;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;

public class PowerBallGameTest {
    @Test
    public void testValidTicket() {
        assertTrue(Ticket.isValid(Arrays.asList(1,2,3,4,5), 10));
    }

    @Test
    public void testInvalidTicketDuplicate() {
        assertFalse(Ticket.isValid(Arrays.asList(1,2,2,4,5), 10));
    }

    @Test
    public void testCalculateWinningsJackpot() {
        PowerBallGame g = new PowerBallGame();
        Ticket winning = new Ticket(Arrays.asList(1,2,3,4,5), 10);
        Ticket same = new Ticket(Arrays.asList(1,2,3,4,5), 10);
        assertEquals(100000000, g.calculateWinnings(same, winning));
    }

    @Test
    public void testCalculateWinningsNoMatch() {
        PowerBallGame g = new PowerBallGame();
        Ticket winning = new Ticket(Arrays.asList(1,2,3,4,5), 10);
        Ticket none = new Ticket(Arrays.asList(6,7,8,9,10), 11);
        assertEquals(0, g.calculateWinnings(none, winning));
    }
}

