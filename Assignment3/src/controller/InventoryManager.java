package controller;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

import mru.tsc.exceptions.NegativePriceException;
import java.io.FileWriter;
import java.io.PrintWriter;
import mru.tsc.model.Toy;
import mru.tsc.model.Figure;
import mru.tsc.model.Animal;
import mru.tsc.model.BoardGame;
import mru.tsc.model.Puzzle;
import mru.tsc.exceptions.MinPlayersGreaterThanMaxException;
import java.io.FileNotFoundException;

public class InventoryManager {
 public InventoryManager() {
        this("res/toys.txt");
    }
    private ArrayList<Toy> toys; // list holding every toy type
    private String fileName; // stores name of inventory file
    
    //added
    private static Logger log() {
        return AppLogger.getLogger(); // shared application log
    }

    /**
     * Creates an InventoryManager and loads the toys from the file.
     *
     * @param fileName the name of the inventory file
     */
    public InventoryManager(String fileName) {
        this.fileName = fileName;
        toys = new ArrayList<Toy>();
        loadToys(); // loads the toys when inventory is created
    }

    /**
     * Reads the toy information from the text file and adds
     * each toy to the ArrayList.
     */
    public void loadToys() {
        toys.clear(); // clears the list
        int lineNumber = 0; // used to report a bad line in the log


        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line = reader.readLine(); // reads the first line

            while (line != null) { // continues until there are no more lines

            	lineNumber++;

                if (!line.trim().isEmpty()) { // skips empty lines
                    try {
                        Toy toy = parseToy(line); // converts line into a toy object

                        if (toy != null) {
                            toys.add(toy); // adds toy to list
                        }
                    } catch (Exception e) { // bad line is skipped, the rest still loads
                        log().warning("Line " + lineNumber + " skipped: " + e);
                    }
                }

                line = reader.readLine();
            }

            
        } catch (Exception e) {
            log().log(Level.SEVERE, "Error reading toys file " + fileName, e);
        }

        log().info("Loaded " + toys.size() + " toys from " + fileName);
    }

    /**
     * Creates a toy object based on the first digit of its serial number.
     * The toy information is separated using semicolons.
     *
     * @param line the line of information read from the file
     * @return the correct toy object based on its serial number
     * @throws NegativePriceException if the toy has a negative price
     * @throws MinPlayersGreaterThanMaxException 
     */
    private Toy parseToy(String line) throws NegativePriceException, MinPlayersGreaterThanMaxException {

        String[] toyInfo = line.split(";"); // separates info using semicolons
        
     // Checks if the line contains the basic toy information
        if (toyInfo.length < 6) {
            throw new IllegalArgumentException("Missing toy information.");
        }

        String serialNumber = toyInfo[0].trim();

        // Checks if the serial number is empty
        if (serialNumber.isEmpty()) {
            throw new IllegalArgumentException("Serial number is missing.");
        }

       
        String name = toyInfo[1].trim(); // gets the toy name
        String brand = toyInfo[2].trim(); // gets the brand

        double price = Double.parseDouble(toyInfo[3].trim()); // gets the price
        int count = Integer.parseInt(toyInfo[4].trim()); // gets quantity
        String age = toyInfo[5].trim(); // gets age

        char firstDigit = serialNumber.charAt(0); // gets first digit of serial number

     // Figures have serial numbers starting with 0 or 1
        if (firstDigit == '0' || firstDigit == '1') {

            if (toyInfo.length < 7) {
                throw new IllegalArgumentException("Missing figure classification.");
            }

            String classification = toyInfo[6].trim();

            return new Figure(serialNumber, name, brand, price,
                    count, age, classification);
        }

     // Animals have serial numbers starting with 2 or 3
        else if (firstDigit == '2' || firstDigit == '3') {

            if (toyInfo.length < 8) {
                throw new IllegalArgumentException("Missing animal information.");
            }

            String material = toyInfo[6].trim();
            String size = toyInfo[7].trim();

            return new Animal(serialNumber, name, brand, price,
                    count, age, material, size);
        }

     // Puzzles have serial numbers starting with 4, 5, or 6
        else if (firstDigit == '4' || firstDigit == '5' || firstDigit == '6') {

            if (toyInfo.length < 7) {
                throw new IllegalArgumentException("Missing puzzle type.");
            }

            String puzzleType = toyInfo[6].trim();

            return new Puzzle(serialNumber, name, brand, price,
                    count, age, puzzleType);
        }
        
        // Board games have serial numbers starting with 7, 8, or 9
        else if (firstDigit == '7' || firstDigit == '8' || firstDigit == '9') {

        	if (toyInfo.length < 8) {
                throw new IllegalArgumentException("Missing board game information.");
            }

            String[] playerNumbers = toyInfo[6].split("-");

            if (playerNumbers.length != 2) {
                throw new IllegalArgumentException("Invalid player numbers.");
            }
            
            int minPlayers = Integer.parseInt(playerNumbers[0].trim());
            int maxPlayers = Integer.parseInt(playerNumbers[1].trim());

            String designers = toyInfo[7].trim();

            return new BoardGame(serialNumber, name, brand, price,
                    count, age, minPlayers, maxPlayers, designers);
			}
        

        throw new IllegalArgumentException("Invalid toy serial number.");

    }

    /**
     * Gets the list of toys currently in the inventory.
     *
     * @return the ArrayList containing all toys
     */
    public ArrayList<Toy> getToys() {
        return toys;
    }

    /**
     * Searches for a toy using its serial number.
     *
     * @param serialNumber the serial number to search for
     * @return a list of toys matching the serial number
     */
    public ArrayList<Toy> searchBySerialNumber(String serialNumber) {

        ArrayList<Toy> results = new ArrayList<Toy>();

        for (Toy toy : toys) {
            if (toy.getSerialNumber().equalsIgnoreCase(serialNumber.trim())) {
                results.add(toy);
            }
        }
        
        log().info("Search by serial number '" + serialNumber.trim() + "' found " + results.size());

        return results;
    }

    /**
     * Searches for toys using their names.
     * The search can match part of a toy's name.
     *
     * @param name the toy name to search for
     * @return a list of toys matching the name
     */
    public ArrayList<Toy> searchByName(String name) {

        ArrayList<Toy> results = new ArrayList<Toy>();

        for (Toy toy : toys) {
            if (toy.getName().toLowerCase().contains(name.toLowerCase())) {
                results.add(toy);
            }
        }
        
        log().info("Search by name '" + name + "' found " + results.size());

        return results;
    }

    /**
     * Searches for toys based on their type.
     *
     * @param type the type of toy to search for
     * @return a list of toys matching the requested type
     */
    public ArrayList<Toy> searchByType(String type) {

        ArrayList<Toy> results = new ArrayList<Toy>();

        for (Toy toy : toys) {

            if (type.equalsIgnoreCase("Figure") && toy instanceof Figure) {
                results.add(toy);
            }

            else if (type.equalsIgnoreCase("Animal") && toy instanceof Animal) {
                results.add(toy);
            }

            else if (type.equalsIgnoreCase("Puzzle") && toy instanceof Puzzle) {
                results.add(toy);
            }

            else if ((type.equalsIgnoreCase("BoardGame")
                    || type.equalsIgnoreCase("Board Game"))
                    && toy instanceof BoardGame) {
                results.add(toy);
            }
        }
        
        log().info("Search by type '" + type + "' found " + results.size());

        return results;
    } 

    /**
     * Purchases one toy if it is in the inventory and available.
     * Reduces the available quantity by one.
     * 
     * @param toy the toy being purchased
     * @return true if the purchase was successful, false otherwise
     */
    public boolean purchase(Toy toy) {

        if (toy != null && toys.contains(toy)) {

            // Checks that the toy is available
            if (toy.getAvailableCount() > 0) {

                // Reduces the available quantity by one
                toy.setAvailableCount(toy.getAvailableCount() - 1);

                log().info("Purchased " + toy.getSerialNumber() + " (" + toy.getName() + "), "
                        + toy.getAvailableCount() + " left");
                return true;
            }
        }

        log().warning("Purchase failed: toy missing or out of stock");
        return false;
       }

    public Toy searchBySerialNum(String sn) {
        for (Toy toy : toys) {
            if (toy.getSerialNumber().equals(sn)) {
                return toy;
            }
        }
        return null;
    }

    public boolean serialNumberExists(String sn) {
        return searchBySerialNum(sn) != null;
    }
    
    private void checkSerial(String sn, String type) {
        String problem = null;

        if (sn == null || sn.length() != 10) {
            problem = "Serial number must be exactly 10 digits.";
        } else {
            for (int i = 0; i < sn.length(); i++) {
                if (sn.charAt(i) < '0' || sn.charAt(i) > '9') {
                    problem = "Serial number must contain only digits.";
                }
            }
        }
        
        if (problem == null) {
            char first = sn.charAt(0);
            String expected;
            if (first <= '1') {
                expected = "Figure";
            } else if (first <= '3') {
                expected = "Animal";
            } else if (first <= '6') {
                expected = "Puzzle";
            } else {
                expected = "BoardGame";
            }

            if (!expected.equals(type)) {
                problem = "Serial number " + sn + " belongs to a " + expected + ", not a " + type + ".";
            } else if (serialNumberExists(sn)) {
                problem = "Serial number " + sn + " already exists.";
            }
        }

        if (problem != null) {
            log().warning("Add rejected: " + problem);
            throw new IllegalArgumentException(problem);
        }
    }


    public void addFigure(String sn, String name, String brand, double price, int availableCount, String ageAppropriate, String classification) 
            throws NegativePriceException {
    	if (price < 0) {
            log().warning("Add rejected: negative price");
            throw new NegativePriceException("Price cannot be negative!");
        }
        checkSerial(sn, "Figure");
        toys.add(new Figure(sn, name, brand, price, availableCount, ageAppropriate, classification));
        log().info("Added Figure " + sn);
     }

    public void addAnimal(String sn, String name, String brand, double price, int availableCount, String ageAppropriate, String material, String size) 
            throws NegativePriceException {
    	if (price < 0) {
            log().warning("Add rejected: negative price");
            throw new NegativePriceException("Price cannot be negative!");
        }
        checkSerial(sn, "Animal");
        toys.add(new Animal(sn, name, brand, price, availableCount, ageAppropriate, material, size));
        log().info("Added Animal " + sn);}

    public void addPuzzle(String sn, String name, String brand, double price, int availableCount, String ageAppropriate, String puzzleType) 
            throws NegativePriceException {
    	if (price < 0) {
            log().warning("Add rejected: negative price");
            throw new NegativePriceException("Price cannot be negative!");
        }
        checkSerial(sn, "Puzzle");
        toys.add(new Puzzle(sn, name, brand, price, availableCount, ageAppropriate, puzzleType));
        log().info("Added Puzzle " + sn);}

    public void addBoardGame(String sn, String name, String brand, double price, int availableCount, String ageAppropriate, int minPlayers, int maxPlayers, String designers) 
            throws NegativePriceException, MinPlayersGreaterThanMaxException {
    	if (price < 0) {
            log().warning("Add rejected: negative price");
            throw new NegativePriceException("Price cannot be negative!");
        }
        checkSerial(sn, "BoardGame");
        try {
            toys.add(new BoardGame(sn, name, brand, price, availableCount, ageAppropriate, minPlayers, maxPlayers, designers));
        } catch (MinPlayersGreaterThanMaxException e) {
            log().warning("Add rejected: " + e.getMessage());
            throw e;
        }
        log().info("Added BoardGame " + sn);}

    
    	public boolean removeToy(Toy toy) {
    	    if (toys.remove(toy)) {
    	        log().info("Removed " + toy.getSerialNumber());
    	        return true;
    	    }

    	    log().warning("Remove failed: toy not in inventory");
    	    return false;
    	}

    public void saveAndExit() {
        try (PrintWriter writer = new PrintWriter(fileName)) {
            for (Toy toy : toys) {
                writer.println(formatToy(toy));
            } // saves toys to file
            log().info("Saved " + toys.size() + " toys to " + fileName);
        } catch (FileNotFoundException e) {
            log().log(Level.SEVERE, "Error saving, file not found: " + fileName, e);
        }
    }

    private String formatToy(Toy toy) {
        String toyFormat = String.format("%s;%s;%s;%.2f;%d;%s",
                toy.getSerialNumber(),
                toy.getName(),
                toy.getBrand(),
                toy.getPrice(),
                toy.getAvailableCount(),
                toy.getAgeAppropriate());
        // places toys attributes in order before going into the file so it can be read again later

        if (toy instanceof Figure) {
            return toyFormat + ";" + ((Figure) toy).getClassification();
        } else if (toy instanceof Animal) {
            return toyFormat + ";" + ((Animal) toy).getMaterial() + ";" + ((Animal) toy).getSize();
        } else if (toy instanceof Puzzle) {
            return toyFormat + ";" + ((Puzzle) toy).getPuzzleType();
        } else if (toy instanceof BoardGame) {
            BoardGame bg = (BoardGame) toy;
            return toyFormat + ";" + bg.getMinPlayers() + "-" + bg.getMaxPlayers() + ";" + bg.getDesigners();
        }
        return toyFormat;}
    
        public ArrayList<Toy> suggestToys(String ageAppropriate, String type) {
            ArrayList<Toy> suggestions = new ArrayList<>();

            for (Toy toy : toys) {
                boolean matchesAge = (ageAppropriate == null || ageAppropriate.isEmpty() || 
                                      toy.getAgeAppropriate().equalsIgnoreCase(ageAppropriate.trim()));
                
                boolean matchesType = (type == null || type.isEmpty() || satisfiesType(toy, type.trim()));
                                

                if (matchesAge && matchesType) {
                    suggestions.add(toy);
                }
            }
            return suggestions;
        }

        private boolean satisfiesType(Toy toy, String type) {
            if (type.equalsIgnoreCase("Figure") && toy instanceof Figure) return true;
            if (type.equalsIgnoreCase("Animal") && toy instanceof Animal) return true;
            if (type.equalsIgnoreCase("Puzzle") && toy instanceof Puzzle) return true;
            if ((type.equalsIgnoreCase("BoardGame") || type.equalsIgnoreCase("Board Game")) && toy instanceof BoardGame) return true;
            return false;
        
    }}
