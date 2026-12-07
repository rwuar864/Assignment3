package mru.tsc.model;
import mru.tsc.exceptions.NegativePriceException;

/**
 * Represents a puzzle toy in the toy store inventory.
 * A puzzle includes additional information about its puzzle type.
 */
public class Puzzle extends Toy {

    private String puzzleType;

    //constructor
    /**
    * Constructs a Puzzle with the specified information.
    *
    * @param serialNumber the unique serial number
    * @param name the name of the toy
    * @param brand the brand of the toy
    * @param price the price of the toy
    * @param availableCount the number available
    * @param ageAppropriate the recommended age group
    * @param puzzleType the type of puzzle
    * @throws NegativePriceException if the price is negative
 */

    public Puzzle(String serialNumber, String name, String brand, double price, int availableCount, String ageAppropriate, String puzzleType)
            throws NegativePriceException{
        super (serialNumber, name, brand, price, availableCount, ageAppropriate);

        this.puzzleType = puzzleType;
    }

    //getters and setters 

    public String getPuzzleType(){
        return puzzleType;
    }

    public void setPuzzleType(String puzzleType){
        this.puzzleType = puzzleType;
    }

    @Override 
    public String toString(){
        return "Serial Number: " + getSerialNumber()
            + "\nName: " + getName()
            + "\nBrand: " + getBrand()
            + "\nPrice: " + getPrice()
            + "\nAvailable Count: " + getAvailableCount()
            + "\nAge Appropriate: " + getAgeAppropriate()
            + "\nPuzzle Type: " + puzzleType;
    }

}
