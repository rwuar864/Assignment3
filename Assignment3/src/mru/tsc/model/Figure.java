package mru.tsc.model;
import mru.tsc.exceptions.NegativePriceException;

/**
 * Represents a figure toy in the toy store inventory.
 * A figure toy includes a classification describing the type of figure.
 */
public class Figure extends Toy {

    private String classification;

    //contsructor
    /**
    * Constructs a Figure toy with the specified information.
    *
    * @param serialNumber the unique serial number
    * @param name the name of the toy
    * @param brand the brand of the toy
    * @param price the price of the toy
    * @param availableCount the number available
    * @param ageAppropriate the recommended age group
    * @param classification the classification of the figure
    * @throws NegativePriceException if the price is negative
  */

    public Figure(String serialNumber, String name, String brand, double price, int availableCount, String ageAppropriate, String classification)
            throws NegativePriceException{
        super(serialNumber, name, brand, price, availableCount, ageAppropriate);

        this.classification = classification;
    }

    //getters and setters 

    public String getClassification(){
        return classification;
    }

    public void setClassification(String classification){
        this.classification = classification;
    }

    @Override 
    public String toString(){
        return "Serial Number: " + getSerialNumber()
            + "\nName: " + getName()
            + "\nBrand: " + getBrand()
            + "\nPrice: " + getPrice()
            + "\nAvailable Count: " + getAvailableCount()
            + "\nAge Appropriate: " + getAgeAppropriate()
            + "\nClassification: " + classification;
    }

}
