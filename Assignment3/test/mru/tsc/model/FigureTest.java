package mru.tsc.model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import mru.tsc.exceptions.NegativePriceException;

public class FigureTest {

    @Test
    public void testGetClassification() throws NegativePriceException {
        Figure figure = new Figure(
            "12345", "Action Figure", "ToyBrand",
            25.0, 10, "8+", "Superhero"
        );

        assertEquals("Superhero", figure.getClassification());
    }

    @Test
    public void testSetClassification() throws NegativePriceException {
        Figure figure = new Figure(
            "12345", "Action Figure", "ToyBrand",
            25.0, 10, "8+", "Superhero"
        );

        figure.setClassification("Fantasy");

        assertEquals("Fantasy", figure.getClassification());
    }
    
    @Test
    public void testGetType() throws NegativePriceException {
        Figure figure = new Figure(
            "12345", "Action Figure", "ToyBrand",
            25.0, 10, "8+", "Superhero"
        );

        assertEquals("Figure", figure.getType());
    }
}
