package mru.tsc.model;
import mru.tsc.exceptions.NegativePriceException;


/**
 * Represents a general toy in the toy store inventory.
 * This is an abstract superclass for all specific types of toys.
 */
public abstract class Toy {

    private String serialNumber;
    private String name;
    private String brand;
    private double price;
    private int availableCount;
    private String ageAppropriate;

    /**
 * Constructs a Toy with the specified inventory information.
 *
 * @param serialNumber the unique serial number of the toy
 * @param name the name of the toy
 * @param brand the brand of the toy
 * @param price the price of the toy
 * @param availableCount the number of toys available
 * @param ageAppropriate the recommended age group for the toy
 * @throws NegativePriceException if the price is negative
 * @throws IllegalArgumentException if the available count is negative

 */

    //constructor 

    public Toy(String serialNumber, String name, String brand, double price, int availableCount, String ageAppropriate) 
            throws NegativePriceException{

        if(price<0){
            throw new NegativePriceException("Price cannot be negative.");
        }
        if (availableCount < 0) {
            throw new IllegalArgumentException("Available count cannot be negative.");
        }

        this.serialNumber = serialNumber;
        this.name = name;
        this.brand = brand;
        this.price = price;
        this.availableCount = availableCount;
        this.ageAppropriate = ageAppropriate;
    }

    //getters and setters added 

    /**
     * * Returns the toy's serial number.
     *
     * @return the serial number
    */


    /**
    * Updates the toy's serial number.
    *
    * @param serialNumber the new serial number
    */
   
    public abstract String getType();
    
    
    public String getSerialNumber(){
        return serialNumber;
    }

    public void setSerialNumber(String serialNumber){
        this.serialNumber = serialNumber;
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getBrand(){
        return brand;
    }

    public void setBrand(String brand){
        this.brand = brand;
    }

    public double getPrice(){
    return price;
    }

    public void setPrice(double price) throws NegativePriceException {
        if (price < 0) {
            throw new NegativePriceException("Price cannot be negative.");
        }

        this.price = price;
    }

    public int getAvailableCount(){
        return availableCount;
    }

    public void setAvailableCount(int availableCount) {
        if (availableCount < 0) {
            throw new IllegalArgumentException("Available count cannot be negative.");
        }

        this.availableCount = availableCount;
    }

    public String getAgeAppropriate(){
        return ageAppropriate;
    }

    public void setAgeAppropriate(String ageAppropriate){
        this.ageAppropriate = ageAppropriate;
    }
    
    @Override
    public String toString() {
        return "Serial Number: " + serialNumber
                + "\nName: " + name
                + "\nBrand: " + brand
                + "\nPrice: " + price
                + "\nAvailable Count: " + availableCount
                + "\nAge Appropriate: " + ageAppropriate;
    }

}
