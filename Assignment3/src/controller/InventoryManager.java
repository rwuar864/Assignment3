package controller;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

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

        try {
            BufferedReader reader = new BufferedReader(new FileReader(fileName));
            String line = reader.readLine(); // reads the first line

            while (line != null) { // continues until there are no more lines

                if (!line.trim().isEmpty()) { // skips empty lines
                    Toy toy = parseToy(line); // converts line into a toy object

                    if (toy != null) {
                        toys.add(toy); // adds toy to list
                    }
                }

                line = reader.readLine();
            }

            reader.close();

        } catch (Exception e) {
            System.out.println("Error reading toys file." + e.getMessage());
        }
    }

    /**
     * Creates a toy object based on the first digit of its serial number.
     * The toy information is separated using semicolons.
     *
     * @param line the line of information read from the file
     * @return the correct toy object based on its serial number
     * @throws NegativePriceException if the toy has a negative price
     */
    private Toy parseToy(String line) throws NegativePriceException {

        String[] toyInfo = line.split(";"); // separates info using semicolons

        String serialNumber = toyInfo[0].trim(); // gets the serial number
        String name = toyInfo[1].trim(); // gets the toy name
        String brand = toyInfo[2].trim(); // gets the brand

        double price = Double.parseDouble(toyInfo[3].trim()); // gets the price
        int count = Integer.parseInt(toyInfo[4].trim()); // gets quantity
        String age = toyInfo[5].trim(); // gets age

        char firstDigit = serialNumber.charAt(0); // gets first digit of serial number

        // Figures have serial numbers starting with 0 or 1
        if (firstDigit == '0' || firstDigit == '1') {

            String classification = toyInfo[6].trim();

            return new Figure(serialNumber, name, brand, price,
                    count, age, classification);
        }

        // Animals have serial numbers starting with 2 or 3
        else if (firstDigit == '2' || firstDigit == '3') {

            String material = toyInfo[6].trim();
            String size = toyInfo[7].trim();

            return new Animal(serialNumber, name, brand, price,
                    count, age, material, size);
        }

        // Puzzles have serial numbers starting with 4, 5, or 6
        else if (firstDigit == '4' || firstDigit == '5'
                || firstDigit == '6') {

            String puzzleType = toyInfo[6].trim();

            return new Puzzle(serialNumber, name, brand, price,
                    count, age, puzzleType);
        }

        // Board games have serial numbers starting with 7, 8, or 9
        else if (firstDigit == '7' || firstDigit == '8' || firstDigit == '9') {

            String[] playerNumbers = toyInfo[6].split("-");

            int minPlayers = Integer.parseInt(playerNumbers[0].trim());
            int maxPlayers = Integer.parseInt(playerNumbers[1].trim());

            String designers = toyInfo[7].trim();

            try {
				return new BoardGame(serialNumber, name, brand, price,
				        count, age, minPlayers, maxPlayers, designers);
			} catch (NegativePriceException e) {
				System.out.println("Negative price");
			} catch (MinPlayersGreaterThanMaxException e) {
				System.out.println("min players greater than max");
			}
        }

        return null;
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

                return true;
            }
        }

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

    public void addFigure(String sn, String name, String brand, double price, int availableCount, String ageAppropriate, String classification) 
            throws NegativePriceException {
        if (price < 0) {
            throw new NegativePriceException("Price cannot be negative!");
        }
        toys.add(new Figure(sn, name, brand, price, availableCount, ageAppropriate, classification));
    }

    public void addAnimal(String sn, String name, String brand, double price, int availableCount, String ageAppropriate, String material, String size) 
            throws NegativePriceException {
        if (price < 0) {
            throw new NegativePriceException("Price cannot be negative!");
        }
        toys.add(new Animal(sn, name, brand, price, availableCount, ageAppropriate, material, size));
    }

    public void addPuzzle(String sn, String name, String brand, double price, int availableCount, String ageAppropriate, String puzzleType) 
            throws NegativePriceException {
        if (price < 0) {
            throw new NegativePriceException("Price cannot be negative!");
        }
        toys.add(new Puzzle(sn, name, brand, price, availableCount, ageAppropriate, puzzleType));
    }

    public void addBoardGame(String sn, String name, String brand, double price, int availableCount, String ageAppropriate, int minPlayers, int maxPlayers, String designers) 
            throws NegativePriceException, MinPlayersGreaterThanMaxException {
        if (price < 0) {
            throw new NegativePriceException("Price cannot be negative!");
        }
        toys.add(new BoardGame(sn, name, brand, price, availableCount, ageAppropriate, minPlayers, maxPlayers, designers));
    }

    public void removeToy(Toy toy) {
        toys.remove(toy);
    }

    public void saveAndExit() {
        try (PrintWriter writer = new PrintWriter(fileName)) {
            for (Toy toy : toys) {
                writer.println(formatToy(toy));
            } // saves toys to file
        } catch (FileNotFoundException e) {
            System.out.println("Error, not found");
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
                
                boolean matchesPrice = true;
                

                if (matchesAge && matchesType && matchesPrice) {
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
            
        
    }
        
        public List<Toy> searchToys(String mode, String query) {
            if (mode == null || query == null) {
                return new ArrayList<>();
            }

            String trimmed = query.trim();
            if (trimmed.isEmpty()) {
                return new ArrayList<>();
            }

            return switch (mode.trim()) {
                case "Serial Number" -> searchBySerialNumber(trimmed);
                case "Name" -> searchByName(trimmed);
                case "Type" -> searchByType(trimmed);
                default -> new ArrayList<>();
            };
        }

        public boolean buyToy(Toy selected) {
            return purchase(selected);
        }
}
