package view;

import java.util.ArrayList;
import java.util.Scanner;
import controller.InventoryManager;
import mru.tsc.model.Toy;
import mru.tsc.exceptions.NegativePriceException;
import mru.tsc.exceptions.MinPlayersGreaterThanMaxException;

public class AppMenu {
    private Scanner scanner;
    private InventoryManager manager;

    public AppMenu() {
        scanner = new Scanner(System.in);
        try {
            manager = new InventoryManager();
        } catch (Exception e) {
            System.out.println("error loading data " + e.getMessage());
        }
    }

    public void showMainMenu() {
        boolean running = true;
        while (running) {
            printWelcomeBanner();
            System.out.println("How We May Help You?");
            System.out.println("(1) Search for a toy");
            System.out.println("(2) Add new toy");
            System.out.println("(3) Remove toy");
            System.out.println("4) Suggest gift");
            System.out.println("(5) Save and exit");
            System.out.print("Enter Option: ");

            String input = scanner.nextLine().trim();
            int choice = parseMenuChoice(input, 1, 5);

            switch (choice) {
                case 1:
                    showSearchMenu();
                    break;
                case 2:
                    showAddToyMenu();
                    break;
                case 3:
                    removeToy();
                    break;
                case 4:
                	suggestGiftsMenu();
                case 5:
                    System.out.println("saving");
                    manager.saveAndExit();
                    System.out.println("save and exit");
                    System.out.println("thanks for visiting");
                    running = false;
                    break;
                default:
                    break;
            }
        }
    }

    private void printWelcomeBanner() {
        System.out.println("----------------------");
        System.out.println("|Welcome to our store!|");
        System.out.println("----------------------");
    }

    private int parseMenuChoice(String input, int min, int max) {
        try {
            int choice = Integer.parseInt(input);
            if (choice < min || choice > max) {
                System.out.println("invalid option");
                return -1;
            }
            return choice;
        } catch (NumberFormatException e) {
            System.out.println("Not an Integer");
            return -1;
        }
    }

    private void showSearchMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("Find toys using:");
            System.out.println("(1) Serial number (SN)");
            System.out.println("(2) Name");
            System.out.println("(3) Type");
            System.out.println("(4) Back to Main Menu");
            System.out.print("Enter Option: ");

            String input = scanner.nextLine().trim();
            int choice = parseMenuChoice(input, 1, 4);

            switch (choice) {
                case 1:
                    searchBySerialNum();
                    break;
                case 2:
                    searchByName();
                    break;
                case 3:
                    searchByType();
                    break;
                case 4:
                    back = true;
                    break;
            }
        }
    }

    private void searchBySerialNum() {
        System.out.print("Enter Serial Number: ");
        String sn = scanner.nextLine();
        Toy toy = manager.searchBySerialNum(sn);
        if (toy != null) {
            System.out.println("Search result:");
            System.out.println(toy.toString());
            purchaseToy(toy);
        } else {
            System.out.println("No toy found with Serial Number: " + sn);
        }
    }

    private void searchByName() {
        System.out.print("Enter Toy Name: ");
        String name = scanner.nextLine();
        ArrayList<Toy> results = manager.searchByName(name);
        
        if (results.isEmpty()) {
            System.out.println("No toys named: " + name);
            return;
        }

        displayResults(results);
    }

    private void searchByType() {
        System.out.print("Enter Toy Type (Figure, Animal, Puzzle, BoardGame): ");
        String type = scanner.nextLine().trim();
        ArrayList<Toy> results = manager.searchByType(type);

        if (results.isEmpty()) {
            System.out.println("No " + type + " toys.");
            return;
        }

        displayResults(results);
    }

    private void displayResults(ArrayList<Toy> results) {
        System.out.println("displaying search results");
        for (int i = 0; i < results.size(); i++) {
            System.out.println("(" + (i + 1) + ") " + results.get(i).toString());
        }
        System.out.println("(" + (results.size() + 1) + ") Back to menu");

        System.out.print("Enter option number: ");
        String input = scanner.nextLine();
        int choice = parseMenuChoice(input, 1, results.size() + 1);

        if (choice > 0 && choice <= results.size()) {
            Toy selectedToy = results.get(choice - 1);
            if (selectedToy.getAvailableCount() > 0) {
                selectedToy.setAvailableCount(selectedToy.getAvailableCount() - 1);
                System.out.println("transaction finished");
            } else {
                System.out.println("Out of stock");
            }
            pressEnterToContinue();
        }
    }

    private void purchaseToy(Toy toy) {
        System.out.print("Do you want to buy this toy (Y/N)? ");
        String resp = scanner.nextLine().trim();
        if (resp.equalsIgnoreCase("Y")) {
            if (toy.getAvailableCount() > 0) {
                toy.setAvailableCount(toy.getAvailableCount() - 1);
                System.out.println("Transaction finished");
            } else {
                System.out.println("Out of stock");
            }
            pressEnterToContinue();
        }
    }

    private void showAddToyMenu() {
        System.out.println("adding new toy");
        String sn = getValidSerialNumber();
        
        System.out.print("enter name: ");
        String name = scanner.nextLine().trim();

        System.out.print("enter brand: ");
        String brand = scanner.nextLine().trim();

        double price = getValidPrice();
        int availableCount = getValidInt("enter available stock: ");
        
        System.out.print("Enter Appropriate Age (e.g., 5 or +5): ");
        String ageAppropriate = scanner.nextLine();  

        char firstDigit = sn.charAt(0);

        try {
            if (firstDigit == '0' || firstDigit == '1') {
                String classification = getFigureType();
                manager.addFigure(sn, name, brand, price, availableCount, ageAppropriate, classification);
            } else if (firstDigit == '2' || firstDigit == '3') {
                System.out.print("Enter Material: ");
                String material = scanner.nextLine().trim();
                String size = getFigureSize();
                manager.addAnimal(sn, name, brand, price, availableCount, ageAppropriate, material, size);
            } else if (firstDigit >= '4' && firstDigit <= '6') {
                String puzzleType = getPuzzleType();
                manager.addPuzzle(sn, name, brand, price, availableCount, ageAppropriate, puzzleType);
            } else if (firstDigit >= '7' && firstDigit <= '9') {
                int minPlayers = getValidInt("Enter minimum number of players: ");
                int maxPlayers = getValidInt("Enter maximum number of players: ");
                if (minPlayers > maxPlayers) {
                    throw new MinPlayersGreaterThanMaxException("Must have more Max players than Min players");
                }
                System.out.print("Enter Designer : ");
                String designers = scanner.nextLine();
                manager.addBoardGame(sn, name, brand, price, availableCount, ageAppropriate, minPlayers, maxPlayers, designers);
            }

            System.out.println("\nNew Toy Added!");
        } catch (NegativePriceException | MinPlayersGreaterThanMaxException e) {
            System.out.println("\nError: " + e.getMessage() + " Toy not added.");
        }

        pressEnterToContinue();
    }

    private String getValidSerialNumber() {
        while (true) {
            System.out.print("Enter Serial Number: ");
            String sn = scanner.nextLine();

            boolean isOnlyDigits = true;
            for (int i = 0; i < sn.length(); i++) {
                if (!Character.isDigit(sn.charAt(i))) {
                    isOnlyDigits = false;
                    break; // Exit loop early if a non-number is found
                }
            }
            if (!isOnlyDigits) {
                System.out.println("Serial number is only numbers");
                continue;
            }
            if (sn.length() != 10) {
                System.out.println("The Serial Number's must be 10 digits");
                continue;
            }
            if (manager.serialNumberExists(sn)) {
                System.out.println("Serial Number already exists");
                continue;
            }
            return sn;
        }
    }
// ensures prices work
    private double getValidPrice() {
        while (true) {
            System.out.print("Enter Toy Price: ");
            try {
                double price = Double.parseDouble(scanner.nextLine().trim());
                if (price < 0) {
                    throw new NegativePriceException("Price cannot be negative");
                }
                return price;
            } catch (NumberFormatException e) {
                System.out.println("Invalid price.");
            } catch (NegativePriceException e) {
                System.out.println(e.getMessage() + " Try again.");
            }
        }
    }

    private int getValidInt(String prompt) {// ensures inputs work
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Not an Integer");
            }
        }
    }

    private String getFigureType() {
        while (true) {
            System.out.print("Enter Classification (Action, Doll, Historic): ");
            String c = scanner.nextLine().trim();
            if (c.equalsIgnoreCase("Action") || c.equalsIgnoreCase("Doll") || c.equalsIgnoreCase("Historic")) {
                return c;
            }
            System.out.println("Invalid classification. Try again.");
        }
    }

    private String getFigureSize() {// allows user to set figure size
        while (true) {
            System.out.print("Enter Size (Small, Medium, Large): ");
            String s = scanner.nextLine().trim();
            if (s.equalsIgnoreCase("Small") || s.equalsIgnoreCase("Medium") || s.equalsIgnoreCase("Large")) {
                return s;
            }
            System.out.println("Invalid size.");
        }
    }

    private String getPuzzleType() {
        while (true) {
            System.out.print("Enter Puzzle Type (Mechanical, Cryptic, Logic, Trivia, Riddle): ");
            String p = scanner.nextLine().trim();
            if (p.equalsIgnoreCase("Mechanical") || p.equalsIgnoreCase("Cryptic") || 
                p.equalsIgnoreCase("Logic") || p.equalsIgnoreCase("Trivia") || p.equalsIgnoreCase("Riddle")) {
                return p;
            }
            System.out.println("Invalid puzzle type.");
        }
    }
// finds toy by number after prompting user
    private void removeToy() {
        System.out.println("Removing an object");
        System.out.print("Enter Serial Number: ");
        String sn = scanner.nextLine().trim();

        Toy toy = manager.searchBySerialNum(sn);
        if (toy != null) {
            System.out.println("Object found:");
            System.out.println(toy.toString());
            System.out.print("Do you want to remove it (Y/N)? ");
            String choice = scanner.nextLine().trim();
            if (choice.equalsIgnoreCase("Y")) {
                manager.removeToy(toy);
                System.out.println("Item removed");
            } else {
                System.out.println("Cancelled. but you still could");
            }
        } else {
            System.out.println("No toy found with: " + sn);
        }

        pressEnterToContinue();//allows users to stop and go
    }

    private void pressEnterToContinue() {
        System.out.print("Press Enter to continue...");
        scanner.nextLine();
    }
    public void suggestGiftsMenu(){
    	System.out.println("Gift suggestions!");
    	System.out.println("Enter target age");
    	String ageInput = scanner.nextLine();
    	System.out.println("Enter toy type");
    	String typeInput = scanner.nextLine();
    	 ArrayList<Toy> suggestions = manager.suggestToys(ageInput, typeInput);
    	 if (suggestions.isEmpty()) {
    		 System.out.println("No matching toys");
    	 }
    	 else {
    		 System.out.println("Matching toys");
    		 for (int i = 0; i < suggestions.size(); i++) {
    	            System.out.println("(" + (i + 1) + ") " + suggestions.get(i));
    	        }
    	 }
    	 System.out.print("Enter the number of the toy you would like to buy: ");
         String chosenToy = scanner.nextLine();
         try {
             int choice = Integer.parseInt(chosenToy);
             if (choice > 0 && choice <= suggestions.size()) {
                 Toy selectedToy = suggestions.get(choice - 1);
                 boolean success = manager.purchase(selectedToy);
                 if (success) {
                     System.out.println("purchased!");
                 } else {
                     System.out.println("Out of stock.");
                 }
             } else {
                 System.out.println("Purchase cancelled.");
             }
         } catch (NumberFormatException e) {
             System.out.println("Invalid input.");
         }
     }
    }
    
    
