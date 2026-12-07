package mru.tsc.model;
import mru.tsc.exceptions.NegativePriceException;

/**
 * Represents an animal toy in the toy store inventory.
 * An animal toy includes additional information about its material and size.
 */
public class Animal extends Toy {

    private String material;
    private String size;

    //constructor 

    /**
    * Constructs an Animal toy with the specified information.
    *
    * @param serialNumber the unique serial number
    * @param name the name of the toy
    * @param brand the brand of the toy
    * @param price the price of the toy
    * @param availableCount the number available
    * @param ageAppropriate the recommended age group
    * @param material the material the animal toy is made from
    * @param size the size of the animal toy
    * @throws NegativePriceException if the price is negative
 */
    public Animal(String serialNumber, String name, String brand, double price, int availableCount, String ageAppropriate, String material, String size)
            throws NegativePriceException{
        super( serialNumber, name, brand, price, availableCount, ageAppropriate);

        this.material = material;
        this.size = size;
    }

    public String getMaterial(){
        return material;
    }

    public void setMaterial(String material){
        this.material = material;
    }

    public String getSize(){
        return size;
    }

    public void setSize(String size){
        this.size = size;
    }

    @Override
    public String toString(){
        return "Serial Number: " + getSerialNumber()
            + "\nName: " + getName()
            + "\nBrand: " + getBrand()
            + "\nPrice: " + getPrice()
            + "\nAvailable Count: " + getAvailableCount()
            + "\nAge Appropriate: " + getAgeAppropriate()
            + "\nMaterial: " + material
            + "\nSize: " + size;
    }



}
