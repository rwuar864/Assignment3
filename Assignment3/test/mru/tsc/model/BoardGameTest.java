package mru.tsc.model;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import mru.tsc.exceptions.MinPlayersGreaterThanMaxException;


public class BoardGameTest {

    @Test
    public void testGetMinPlayers() throws Exception {
        BoardGame game = new BoardGame(
            "12345", "Monopoly", "Hasbro",
            30.0, 5, "8+", 2, 6, "Charles Darrow"
        );

        assertEquals(2, game.getMinPlayers());
    }
    
    @Test
    public void testGetMaxPlayers() throws Exception {
        BoardGame game = new BoardGame(
            "12345", "Monopoly", "Hasbro",
            30.0, 5, "8+", 2, 6, "Charles Darrow"
        );

        assertEquals(6, game.getMaxPlayers());
    }

    @Test
    public void testGetDesigners() throws Exception {
        BoardGame game = new BoardGame(
            "12345", "Monopoly", "Hasbro",
            30.0, 5, "8+", 2, 6, "Charles Darrow"
        );

        assertEquals("Charles Darrow", game.getDesigners());
    }

    @Test
    public void testSetDesigners() throws Exception {
        BoardGame game = new BoardGame(
            "12345", "Monopoly", "Hasbro",
            30.0, 5, "8+", 2, 6, "Charles Darrow"
        );

        game.setDesigners("New Designer");

        assertEquals("New Designer", game.getDesigners());
    }

    @Test
    public void testSetMinPlayers() throws Exception {
        BoardGame game = new BoardGame(
            "12345", "Monopoly", "Hasbro",
            30.0, 5, "8+", 2, 6, "Charles Darrow"
        );

        game.setMinPlayers(3);

        assertEquals(3, game.getMinPlayers());
    }

    @Test
    public void testSetMaxPlayers() throws Exception {
        BoardGame game = new BoardGame(
            "12345", "Monopoly", "Hasbro",
            30.0, 5, "8+", 2, 6, "Charles Darrow"
        );

        game.setMaxPlayers(8);

        assertEquals(8, game.getMaxPlayers());
    }

    @Test
    public void testInvalidPlayerCount() {
        assertThrows(MinPlayersGreaterThanMaxException.class, () -> {
            new BoardGame(
                "12345", "Monopoly", "Hasbro",
                30.0, 5, "8+", 8, 2, "Charles Darrow"
            );
        });
    }

    @Test
    public void testSetMinPlayersInvalid() throws Exception {
        BoardGame game = new BoardGame(
            "12345", "Monopoly", "Hasbro",
            30.0, 5, "8+", 2, 6, "Charles Darrow"
        );

        assertThrows(IllegalArgumentException.class, () -> {
            game.setMinPlayers(8);
        });
    }
    
    @Test
    public void testGetType() throws Exception {
        BoardGame game = new BoardGame(
            "12345", "Monopoly", "Hasbro",
            30.0, 5, "8+", 2, 6, "Charles Darrow"
        );

        assertEquals("BoardGame", game.getType());
    }
}

