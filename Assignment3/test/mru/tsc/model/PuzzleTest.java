package mru.tsc.model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import mru.tsc.exceptions.NegativePriceException;

public class PuzzleTest {

    @Test
    public void testGetPuzzleType() throws NegativePriceException {
        Puzzle puzzle = new Puzzle(
            "12345", "Jigsaw Puzzle", "ToyBrand",
            15.0, 8, "6+", "Jigsaw"
        );

        assertEquals("Jigsaw", puzzle.getPuzzleType());
    }

    @Test
    public void testSetPuzzleType() throws NegativePriceException {
        Puzzle puzzle = new Puzzle(
            "12345", "Jigsaw Puzzle", "ToyBrand",
            15.0, 8, "6+", "Jigsaw"
        );

        puzzle.setPuzzleType("3D");

        assertEquals("3D", puzzle.getPuzzleType());
    }
    
    @Test
    public void testGetType() throws NegativePriceException {
        Puzzle puzzle = new Puzzle(
            "12345", "Jigsaw Puzzle", "ToyBrand",
            15.0, 8, "6+", "Jigsaw"
        );

        assertEquals("Puzzle", puzzle.getType());
    }
}
