package mru.tsc.model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import mru.tsc.exceptions.NegativePriceException;

public class AnimalTest {

    @Test
    public void testGetMaterial() throws NegativePriceException {
        Animal animal = new Animal(
            "12345", "Teddy Bear", "ToyBrand",
            20.0, 5, "3+", "Cotton", "Small"
        );

        assertEquals("Cotton", animal.getMaterial());
    }

    @Test
    public void testSetMaterial() throws NegativePriceException {
        Animal animal = new Animal(
            "12345", "Teddy Bear", "ToyBrand",
            20.0, 5, "3+", "Cotton", "Small"
        );

        animal.setMaterial("Wool");

        assertEquals("Wool", animal.getMaterial());
    }

    @Test
    public void testGetSize() throws NegativePriceException {
        Animal animal = new Animal(
            "12345", "Teddy Bear", "ToyBrand",
            20.0, 5, "3+", "Cotton", "Small"
        );

        assertEquals("Small", animal.getSize());
    }

    @Test
    public void testSetSize() throws NegativePriceException {
        Animal animal = new Animal(
            "12345", "Teddy Bear", "ToyBrand",
            20.0, 5, "3+", "Cotton", "Small"
        );

        animal.setSize("Large");

        assertEquals("Large", animal.getSize());
    }
    
    @Test
    public void testGetType() throws NegativePriceException {
        Animal animal = new Animal(
            "12345", "Teddy Bear", "ToyBrand",
            20.0, 5, "3+", "Cotton", "Small"
        );

        assertEquals("Animal", animal.getType());
    }
}
