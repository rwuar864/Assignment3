package mru.tsc.model;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import controller.InventoryManager;
import mru.tsc.exceptions.NegativePriceException;
import mru.tsc.model.Toy;

public class InventoryManagerTest {

    @TempDir
    Path tempDir;

    private InventoryManager manager;

    @BeforeEach
    public void setUp() throws IOException {

        // Create a temporary toys file for testing
        Path file = tempDir.resolve("toys.txt");

        String toyData =
                "0123456789;Test Figure;Hasbro;10.0;5;3+;Action\n" +
                "1123456789;Out of Stock Figure;Hasbro;10.0;0;3+;Action";

        Files.writeString(file, toyData);

        // Load the temporary file
        manager = new InventoryManager(file.toString());
    }

    @Test
    public void testLoadToys() {

        assertEquals(2, manager.getToys().size());
    }

    @Test
    public void testSearchBySerialNumber() {

        assertEquals(1, manager.searchBySerialNumber("0123456789").size());
    }

    @Test
    public void testSearchByName() {

        assertEquals(1, manager.searchByName("Test Figure").size());
    }

    @Test
    public void testSearchByType() {

        assertEquals(2, manager.searchByType("Figure").size());
    }

    @Test
    public void testPurchaseToy() {

        Toy toy = manager.searchBySerialNumber("0123456789").get(0);

        assertTrue(manager.purchase(toy));
        assertEquals(4, toy.getAvailableCount());
    }

    @Test
    public void testPurchaseOutOfStockToy() {

        Toy toy = manager.searchBySerialNumber("1123456789").get(0);

        assertFalse(manager.purchase(toy));
        assertEquals(0, toy.getAvailableCount());
    }
    @Test
    public void testAddFigure() throws Exception {

        manager.addFigure("0123456780", "New Figure", "Hasbro",
                15.0, 5, "3+", "Action");

        assertEquals(3, manager.getToys().size());
    }

    @Test
    public void testAddAnimal() throws Exception {

        manager.addAnimal("2123456780", "New Animal", "Lego",
                20.0, 3, "5+", "Plastic", "Small");

        assertEquals(3, manager.getToys().size());
    }

    @Test
    public void testAddPuzzle() throws Exception {

        manager.addPuzzle("4123456780", "New Puzzle", "Ravensburger",
                12.0, 4, "6+", "Jigsaw");

        assertEquals(3, manager.getToys().size());
    }

    @Test
    public void testAddBoardGame() throws Exception {

        manager.addBoardGame("7123456780", "New Game", "Hasbro",
                25.0, 2, "8+", 2, 4, "John Smith");

        assertEquals(3, manager.getToys().size());
    }
    @Test
    public void testDuplicateSerialNumber() {

        assertThrows(IllegalArgumentException.class, () -> {
            manager.addFigure("0123456789", "Duplicate Figure", "Hasbro",
                    15.0, 5, "3+", "Action");
        });
    }

    @Test
    public void testInvalidSerialNumberLength() {

        assertThrows(IllegalArgumentException.class, () -> {
            manager.addFigure("12345", "Invalid Figure", "Hasbro",
                    15.0, 5, "3+", "Action");
        });
    }

    @Test
    public void testNegativePrice() {

        assertThrows(NegativePriceException.class, () -> {
            manager.addFigure("0123456780", "Negative Figure", "Hasbro",
                    -10.0, 5, "3+", "Action");
        });
    }
    
    @Test
    public void testRemoveToy() {

        Toy toy = manager.searchBySerialNumber("0123456789").get(0);

        assertTrue(manager.removeToy(toy));
        assertEquals(1, manager.getToys().size());
    }
    
    @Test
    public void testRemoveToyNotInInventory() throws NegativePriceException {

        Toy toy = new Figure("0123456780", "New Figure", "Hasbro",
                10.0, 5, "3+", "Action");

        assertFalse(manager.removeToy(toy));
        assertEquals(2, manager.getToys().size());
    }
    
    @Test
    public void testPurchaseNullToy() {

        assertFalse(manager.purchase(null));
        assertEquals(2, manager.getToys().size());
    }
    
    @Test
    public void testSaveAndLoadToys() {

        manager.saveAndExit();

        InventoryManager newManager = new InventoryManager(
                tempDir.resolve("toys.txt").toString());

        assertEquals(2, newManager.getToys().size());
    }
    
    @Test
    public void testSuggestToysByAge() {

        assertEquals(2, manager.suggestToys("3+", null).size());
    }

    @Test
    public void testSuggestToysByType() {

        assertEquals(2, manager.suggestToys(null, "Figure").size());
    }

    @Test
    public void testSuggestToysByAgeAndType() {

        assertEquals(2, manager.suggestToys("3+", "Figure").size());
    }

    @Test
    public void testSuggestAllToys() {

        assertEquals(2, manager.suggestToys(null, null).size());
    }
}
