
package controller;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import mru.tsc.model.Toy;

public class AddRemoveController {

    @FXML
    private ComboBox<String> toyTypeComboBox;

    @FXML private TextField serialNumberField;
    @FXML private TextField nameField;
    @FXML private TextField brandField;
    @FXML private TextField priceField;
    @FXML private TextField quantityField;
    @FXML private TextField ageField;

    @FXML private TextField classificationField;
    @FXML private TextField materialField;
    @FXML private TextField sizeField;
    @FXML private TextField puzzleTypeField;
    @FXML private TextField minPlayersField;
    @FXML private TextField maxPlayersField;
    @FXML private TextField designersField;

    @FXML private TextField removeSerialNumberField;

    @FXML private Label addMessageLabel;
    @FXML private Label removeMessageLabel;

    private InventoryManager inventoryManager;

    @FXML
    public void initialize() {
        toyTypeComboBox.getItems().addAll(
            "Figure", "Animal", "Puzzle", "Board Game"
        );
    }

    public void setInventoryManager(InventoryManager inventoryManager) {
        this.inventoryManager = inventoryManager;
    }

    @FXML
    private void addToy() {

        if (inventoryManager == null) {
            addMessageLabel.setText("Inventory is not connected.");
            return;
        }

        try {
            String type = toyTypeComboBox.getValue();

            if (type == null) {
                addMessageLabel.setText("Please select a toy type.");
                return;
            }

            String serial = serialNumberField.getText().trim();
            String name = nameField.getText().trim();
            String brand = brandField.getText().trim();
            String age = ageField.getText().trim();

            if (serial.isEmpty() || name.isEmpty()
                    || brand.isEmpty() || age.isEmpty()
                    || priceField.getText().trim().isEmpty()
                    || quantityField.getText().trim().isEmpty()) {

                addMessageLabel.setText("Complete all required fields.");
                return;
            }

            // Check serial number prefix.
            char firstDigit = serial.charAt(0);

            boolean correctPrefix =
                (type.equals("Figure") && (firstDigit == '0' || firstDigit == '1'))
                || (type.equals("Animal") && (firstDigit == '2' || firstDigit == '3'))
                || (type.equals("Puzzle") && (firstDigit == '4' || firstDigit == '5' || firstDigit == '6'))
                || (type.equals("Board Game") && (firstDigit == '7' || firstDigit == '8' || firstDigit == '9'));

            if (!correctPrefix) {
                addMessageLabel.setText("Serial number does not match toy type.");
                return;
            }

            if (inventoryManager.serialNumberExists(serial)) {
                addMessageLabel.setText("Serial number already exists.");
                return;
            }

            double price = Double.parseDouble(priceField.getText().trim());
            int quantity = Integer.parseInt(quantityField.getText().trim());

            if (quantity < 0) {
                addMessageLabel.setText("Quantity cannot be negative.");
                return;
            }

            switch (type) {

                case "Figure":
                    if (classificationField.getText().trim().isEmpty()) {
                        addMessageLabel.setText("Enter a classification.");
                        return;
                    }

                    inventoryManager.addFigure(
                        serial, name, brand, price, quantity, age,
                        classificationField.getText().trim()
                    );
                    break;

                case "Animal":
                    if (materialField.getText().trim().isEmpty()
                            || sizeField.getText().trim().isEmpty()) {
                        addMessageLabel.setText("Enter material and size.");
                        return;
                    }

                    inventoryManager.addAnimal(
                        serial, name, brand, price, quantity, age,
                        materialField.getText().trim(),
                        sizeField.getText().trim()
                    );
                    break;

                case "Puzzle":
                    if (puzzleTypeField.getText().trim().isEmpty()) {
                        addMessageLabel.setText("Enter a puzzle type.");
                        return;
                    }

                    inventoryManager.addPuzzle(
                        serial, name, brand, price, quantity, age,
                        puzzleTypeField.getText().trim()
                    );
                    break;

                case "Board Game":
                    if (minPlayersField.getText().trim().isEmpty()
                            || maxPlayersField.getText().trim().isEmpty()
                            || designersField.getText().trim().isEmpty()) {
                        addMessageLabel.setText("Complete all board game fields.");
                        return;
                    }

                    int minPlayers = Integer.parseInt(minPlayersField.getText().trim());
                    int maxPlayers = Integer.parseInt(maxPlayersField.getText().trim());

                    inventoryManager.addBoardGame(
                        serial, name, brand, price, quantity, age,
                        minPlayers, maxPlayers,
                        designersField.getText().trim()
                    );
                    break;
            }

            inventoryManager.saveAndExit();
            addMessageLabel.setText("Toy successfully added!");

        } catch (NumberFormatException e) {
            addMessageLabel.setText("Enter valid numbers for price, quantity and players.");

        } catch (Exception e) {
            addMessageLabel.setText("Could not add toy: " + e.getMessage());
        }
    }

    @FXML
    private void removeToy() {

        if (inventoryManager == null) {
            removeMessageLabel.setText("Inventory is not connected.");
            return;
        }

        String serial = removeSerialNumberField.getText().trim();

        if (serial.isEmpty()) {
            removeMessageLabel.setText("Enter a serial number.");
            return;
        }

        Toy toyToRemove = null;

        for (Toy toy : inventoryManager.getToys()) {
            if (toy.getSerialNumber().equalsIgnoreCase(serial)) {
                toyToRemove = toy;
                break;
            }
        }

        if (toyToRemove == null) {
            removeMessageLabel.setText("Toy not found.");
            return;
        }

        inventoryManager.removeToy(toyToRemove);
        inventoryManager.saveAndExit();

        removeMessageLabel.setText("Toy successfully removed!");
    }
}

