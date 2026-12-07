package mru.tsc.model;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import mru.tsc.exceptions.NegativePriceException;

public class ToyTest {

    @Test
    public void testGetters() throws NegativePriceException {
        Animal animal = new Animal(
            "12345", "Teddy Bear", "ToyBrand",
            20.0, 5, "3+", "Cotton", "Small"
        );

        assertEquals("12345", animal.getSerialNumber());
        assertEquals("Teddy Bear", animal.getName());
        assertEquals("ToyBrand", animal.getBrand());
        assertEquals(20.0, animal.getPrice());
        assertEquals(5, animal.getAvailableCount());
        assertEquals("3+", animal.getAgeAppropriate());
    }

    @Test
    public void testSetters() throws NegativePriceException {
        Animal animal = new Animal(
            "12345", "Teddy Bear", "ToyBrand",
            20.0, 5, "3+", "Cotton", "Small"
        );

        animal.setSerialNumber("67890");
        animal.setName("Doll");
        animal.setBrand("NewBrand");
        animal.setPrice(35.0);
        animal.setAvailableCount(10);
        animal.setAgeAppropriate("5+");

        assertEquals("67890", animal.getSerialNumber());
        assertEquals("Doll", animal.getName());
        assertEquals("NewBrand", animal.getBrand());
        assertEquals(35.0, animal.getPrice());
        assertEquals(10, animal.getAvailableCount());
        assertEquals("5+", animal.getAgeAppropriate());
    }

    @Test
    public void testNegativePriceConstructor() {
        assertThrows(NegativePriceException.class, () -> {
            new Animal(
                "12345", "Teddy Bear", "ToyBrand",
                -20.0, 5, "3+", "Cotton", "Small"
            );
        });
    }

    @Test
    public void testNegativePriceSetter() throws NegativePriceException {
        Animal animal = new Animal(
            "12345", "Teddy Bear", "ToyBrand",
            20.0, 5, "3+", "Cotton", "Small"
        );

        assertThrows(NegativePriceException.class, () -> {
            animal.setPrice(-10.0);
        });
    }
    
    @Test
    public void testNegativeAvailableCount() throws NegativePriceException {

        Animal animal = new Animal(
            "12345", "Teddy Bear", "ToyBrand",
            20.0, 5, "3+", "Cotton", "Small"
        );

        assertThrows(IllegalArgumentException.class, () -> {
            animal.setAvailableCount(-5);
        });
    }
}
