package mru.tsc.model;
import mru.tsc.exceptions.NegativePriceException;
import mru.tsc.exceptions.MinPlayersGreaterThanMaxException;

/**
 * Represents a board game toy in the toy store inventory.
 * A board game includes its minimum and maximum number of players
 * and the names of its designers.
 */
public class BoardGame extends Toy {

    private int minPlayers;
    private int maxPlayers;
    private String designers;

    //constructor
    /**
    * Constructs a BoardGame with the specified information.
    *
    * @param serialNumber the unique serial number
    * @param name the name of the toy
    * @param brand the brand of the toy
    * @param price the price of the toy
    * @param availableCount the number available
    * @param ageAppropriate the recommended age group
    * @param minPlayers the minimum number of players
    * @param maxPlayers the maximum number of players
    * @param designers the designers of the board game
    * @throws NegativePriceException if the price is negative
    * @throws MinPlayersGreaterThanMaxException if the minimum number of players exceeds the maximum
 */

    public BoardGame(String serialNumber, String name, String brand, double price, int availableCount, String ageAppropriate, int minPlayers, int maxPlayers, String designers)
            throws NegativePriceException, MinPlayersGreaterThanMaxException{
        super(serialNumber,name, brand,price,availableCount, ageAppropriate);
    
        // added
        if (minPlayers < 1 || maxPlayers < 1) {
            throw new IllegalArgumentException("Player counts must be greater than zero.");
        }
        
        if(minPlayers > maxPlayers){
            throw new MinPlayersGreaterThanMaxException(
                "Minimum players cannot be greater than maximum players. ");
            
        }

        this.minPlayers = minPlayers;
        this.maxPlayers = maxPlayers;
        this.designers = designers;
    }

    // added
    @Override
    public String getType() {
        return "BoardGame";
    }
    
    //getters and setters

    public int getMinPlayers(){
        return minPlayers;
    }

    public void setMinPlayers(int minPlayers){
    	
    	if (minPlayers < 1) {
            throw new IllegalArgumentException("Minimum players must be greater than zero.");
        }

        if (minPlayers > maxPlayers){
            throw new IllegalArgumentException(
                "Minimum players cannot be greater than maximum players.");
            
        }
        this.minPlayers = minPlayers;
    }

    public int getMaxPlayers(){
        return maxPlayers;
    }

    public void setMaxPlayers(int maxPlayers){
    	if (maxPlayers < 1) {
            throw new IllegalArgumentException("Maximum players must be greater than zero.");
        }
    	
        if(minPlayers > maxPlayers){
            throw new IllegalArgumentException(
                "Minimum players cannot be greater than maximum players. ");
            
        }
        this.maxPlayers = maxPlayers;
    }

    public String getDesigners(){
        return designers;
    }

    public void setDesigners(String designers){
        this.designers = designers;
    }

    //replaced
    @Override
    public String toString() {
        return super.toString()
                + "\nMinimum Players: " + minPlayers
                + "\nMaximum Players: " + maxPlayers
                + "\nDesigners: " + designers;
    }

}
