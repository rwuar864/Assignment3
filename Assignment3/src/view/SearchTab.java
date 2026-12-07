package view;

import controller.InventoryManager;
import java.util.List;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.RadioButton;
import javafx.scene.control.Separator;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import mru.tsc.model.Toy;


public class SearchTab {

    private static final String ACTIVE_LABEL_STYLE = "-fx-text-fill: #c62828; -fx-font-weight: bold;";
    private static final String NORMAL_LABEL_STYLE = "-fx-text-fill: #2d3748;";

    private final InventoryManager controller;
    private final BorderPane view;

    private final ToggleGroup searchGroup = new ToggleGroup();
    private final RadioButton rbSerial = new RadioButton("Serial Number");
    private final RadioButton rbName = new RadioButton("Name");
    private final RadioButton rbType = new RadioButton("Type");

    private final Label lblSerial = new Label("Serial Number");
    private final Label lblName = new Label("Name");
    private final Label lblType = new Label("Type");

    private final TextField txtSerial = new TextField();
    private final TextField txtName = new TextField();
    private final TextField txtType = new TextField();

    private final Button btnSearch = new Button("Search");
    private final Button btnClear = new Button("Clear");
    private final Button btnBuy = new Button("Buy");

    private final ObservableList<Toy> toyItems = FXCollections.observableArrayList();
    private final ListView<Toy> toyListView = new ListView<>(toyItems);
    private final Label statusLabel = new Label("Ready");

    public SearchTab(InventoryManager controller) {
        this.controller = controller;
        this.view = new BorderPane();
        configureControls();
        layoutControls();
        wireEvents();
        refreshInventory();
    }

    private void configureControls() {
        rbSerial.setToggleGroup(searchGroup);
        rbName.setToggleGroup(searchGroup);
        rbType.setToggleGroup(searchGroup);
        rbSerial.setSelected(true);

        txtSerial.setPromptText("Enter SN: ");
        txtName.setPromptText("Enter toy name: ");
        txtType.setPromptText("Enter type (Figure,Board Game, etc) ");

        txtSerial.setPrefWidth(180);
        txtName.setPrefWidth(180);
        txtType.setPrefWidth(180);

        btnSearch.setPrefWidth(85);
        btnClear.setPrefWidth(85);
        btnBuy.setPrefWidth(110);

        styleButton(btnSearch, "#e2e8f0", "#1a202c");
        styleButton(btnClear, "#e2e8f0", "#1a202c");
        styleButton(btnBuy, "#e2e8f0", "#1a202c");

        toyListView.setPlaceholder(new Label("No toys found."));
        toyListView.setCellFactory(lv -> new ListCell<>() {
            @Override
            protected void updateItem(Toy item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                } else {
                    setText(formatToyForDisplay(item));
                }
            }
        });

        statusLabel.setStyle("-fx-text-fill: #4a5568; -fx-font-size: 12px;");
        updateActiveSearchFieldStyle();
    }

    private void layoutControls() {
        view.setPadding(new Insets(10, 20, 18, 20));

        //search panel
        VBox leftPanel = new VBox(14);
        leftPanel.setPrefWidth(310);
        leftPanel.setPadding(new Insets(10, 18, 10, 8));
        leftPanel.setStyle("-fx-border-color: #cbd5e0; -fx-border-width: 0 1 0 0;");

        Label searchHeading = new Label("Search Inventory :");
        searchHeading.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: #1a202c;");

        HBox radioRow = new HBox(12, rbSerial, rbName, rbType);
        radioRow.setAlignment(Pos.CENTER_LEFT);

        GridPane formGrid = new GridPane();
        formGrid.setHgap(12);
        formGrid.setVgap(14);
        formGrid.add(lblSerial, 0, 0);
        formGrid.add(txtSerial, 1, 0);
        formGrid.add(lblName, 0, 1);
        formGrid.add(txtName, 1, 1);
        formGrid.add(lblType, 0, 2);
        formGrid.add(txtType, 1, 2);

        HBox buttonRow = new HBox(16, btnSearch, btnClear);
        buttonRow.setAlignment(Pos.CENTER_LEFT);
        buttonRow.setPadding(new Insets(12, 0, 0, 0));

        leftPanel.getChildren().addAll(searchHeading, radioRow, new Separator(), formGrid, buttonRow, statusLabel);


        VBox rightPanel = new VBox(14);
        rightPanel.setPadding(new Insets(6, 8, 0, 18));
        VBox.setVgrow(toyListView, Priority.ALWAYS);

        toyListView.setStyle("-fx-control-inner-background: #ffffff; -fx-border-color: #cbd5e0;");

        HBox buyBar = new HBox(btnBuy);
        buyBar.setAlignment(Pos.CENTER);
        buyBar.setPadding(new Insets(4, 0, 0, 0));

        rightPanel.getChildren().addAll(toyListView, buyBar);

        view.setLeft(leftPanel);
        view.setCenter(rightPanel);
    }

    private void wireEvents() {
        searchGroup.selectedToggleProperty().addListener((obs, oldToggle, newToggle) -> updateActiveSearchFieldStyle());

        btnSearch.setOnAction(this::handleSearch);
        btnClear.setOnAction(this::handleClear);
        btnBuy.setOnAction(this::handleBuy);
//Enter to search
        txtSerial.setOnAction(this::handleSearch);
        txtName.setOnAction(this::handleSearch);
        txtType.setOnAction(this::handleSearch);
    }

    private void updateActiveSearchFieldStyle() {
        boolean serialSelected = rbSerial.isSelected();
        boolean nameSelected = rbName.isSelected();
        boolean typeSelected = rbType.isSelected();

        lblSerial.setStyle(serialSelected ? ACTIVE_LABEL_STYLE : NORMAL_LABEL_STYLE);
        lblName.setStyle(nameSelected ? ACTIVE_LABEL_STYLE : NORMAL_LABEL_STYLE);
        lblType.setStyle(typeSelected ? ACTIVE_LABEL_STYLE : NORMAL_LABEL_STYLE);

        txtSerial.setDisable(!serialSelected);
        txtName.setDisable(!nameSelected);
        txtType.setDisable(!typeSelected);

        if (serialSelected) {
            txtSerial.requestFocus();
        } else if (nameSelected) {
            txtName.requestFocus();
        } else if (typeSelected) {
            txtType.requestFocus();
        }
    }

    private void handleSearch(ActionEvent event) {
        String query;
        String searchtype;

        if (rbSerial.isSelected()) {
            searchtype = "Serial Number";
            query = txtSerial.getText().trim();
        } else if (rbName.isSelected()) {
            searchtype = "Name";
            query = txtName.getText().trim();
        } else {
            searchtype = "Type";
            query = txtType.getText().trim();
        }

        if (query.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Missing Search Input",
                    "Please enter a " + searchtype + " before searching.");
            return;
        }

        List<Toy> results = controller.searchToys(searchtype, query);
        if (results == null) {
            results = List.of();
        }

        toyItems.setAll(results);
        statusLabel.setText("Found " + results.size() + " toy(s) by " + searchtype + ".");
    }

    private void handleClear(ActionEvent event) {
        txtSerial.clear();
        txtName.clear();
        txtType.clear();
        rbSerial.setSelected(true);
        updateActiveSearchFieldStyle();
        refreshInventory();
        statusLabel.setText("Cleared filters. Showing full inventory.");
    }

    private void handleBuy(ActionEvent event) {
        Toy selected = toyListView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert(Alert.AlertType.INFORMATION, "No Toy Selected",
                    "Select a toy from the list first, then click Buy.");
            return;
        }

        boolean purchased = controller.buyToy(selected);
        if (purchased) {
            toyListView.refresh();
            statusLabel.setText("Purchased 1x \"" + selected.getName() + "\". Remaining: "
                    + selected.getAvailableCount());
            showAlert(Alert.AlertType.INFORMATION, "Purchase Complete",
                    "Bought \"" + selected.getName() + "\" (SN: " + selected.getSerialNumber() + ").");
        } else {
            showAlert(Alert.AlertType.WARNING, "Out of Stock",
                    "\"" + selected.getName() + "\" has no remaining stock.");
        }
    }


    public void refreshInventory() {
        List<Toy> allToys = controller.getToys();
        toyItems.setAll(allToys);
        statusLabel.setText("There are " + allToys.size() + " toy(s) in inventory.");
    }

    private String formatToyForDisplay(Toy toy) {
        return String.format("[%s] %s | Type: %s | Brand: %s | $%.2f | Stock: %d | Age: %s",
                toy.getSerialNumber(),
                toy.getName(),
                toy.getClass().getSimpleName(),
                toy.getBrand(),
                toy.getPrice(),
                toy.getAvailableCount(),
                toy.getAgeAppropriate());
    }

    private void styleButton(Button button, String bgHex, String textHex) {
        button.setStyle("-fx-background-color: " + bgHex + "; -fx-text-fill: " + textHex
                + "; -fx-border-color: #a0aec0; -fx-border-radius: 3; -fx-background-radius: 3; -fx-cursor: hand;");
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }


    public BorderPane getView() {
        return view;
    }
}package view;

import controller.InventoryManager;
import java.util.List;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.RadioButton;
import javafx.scene.control.Separator;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import mru.tsc.model.Toy;


public class SearchTab {

    private static final String ACTIVE_LABEL_STYLE = "-fx-text-fill: #c62828; -fx-font-weight: bold;";
    private static final String NORMAL_LABEL_STYLE = "-fx-text-fill: #2d3748;";

    private final InventoryManager controller;
    private final BorderPane view;

    private final ToggleGroup searchGroup = new ToggleGroup();
    private final RadioButton rbSerial = new RadioButton("Serial Number");
    private final RadioButton rbName = new RadioButton("Name");
    private final RadioButton rbType = new RadioButton("Type");

    private final Label lblSerial = new Label("Serial Numbe");
    private final Label lblName = new Label("Name");
    private final Label lblType = new Label("Type");

    private final TextField txtSerial = new TextField();
    private final TextField txtName = new TextField();
    private final TextField txtType = new TextField();

    private final Button btnSearch = new Button("Search");
    private final Button btnClear = new Button("Clear");
    private final Button btnBuy = new Button("Buy");

    private final ObservableList<Toy> toyItems = FXCollections.observableArrayList();
    private final ListView<Toy> toyListView = new ListView<>(toyItems);
    private final Label statusLabel = new Label("Ready");

    public SearchTab(InventoryManager controller) {
        this.controller = controller;
        this.view = new BorderPane();
        configureControls();
        layoutControls();
        wireEvents();
        refreshInventory();
    }

    private void configureControls() {
        rbSerial.setToggleGroup(searchGroup);
        rbName.setToggleGroup(searchGroup);
        rbType.setToggleGroup(searchGroup);
        rbSerial.setSelected(true);

        txtSerial.setPromptText("Enter SN: ");
        txtName.setPromptText("Enter toy name: ");
        txtType.setPromptText("Enter type (Figure,Board Game, etc) ");

        txtSerial.setPrefWidth(180);
        txtName.setPrefWidth(180);
        txtType.setPrefWidth(180);

        btnSearch.setPrefWidth(85);
        btnClear.setPrefWidth(85);
        btnBuy.setPrefWidth(110);

        styleButton(btnSearch, "#e2e8f0", "#1a202c");
        styleButton(btnClear, "#e2e8f0", "#1a202c");
        styleButton(btnBuy, "#e2e8f0", "#1a202c");

        toyListView.setPlaceholder(new Label("No toys found."));
        toyListView.setCellFactory(lv -> new ListCell<>() {
            @Override
            protected void updateItem(Toy item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                } else {
                    setText(formatToyForDisplay(item));
                }
            }
        });

        statusLabel.setStyle("-fx-text-fill: #4a5568; -fx-font-size: 12px;");
        updateActiveSearchFieldStyle();
    }

    private void layoutControls() {
        view.setPadding(new Insets(10, 20, 18, 20));

        //search panel
        VBox leftPanel = new VBox(14);
        leftPanel.setPrefWidth(310);
        leftPanel.setPadding(new Insets(10, 18, 10, 8));
        leftPanel.setStyle("-fx-border-color: #cbd5e0; -fx-border-width: 0 1 0 0;");

        Label searchHeading = new Label("Search Inventory :");
        searchHeading.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: #1a202c;");

        HBox radioRow = new HBox(12, rbSerial, rbName, rbType);
        radioRow.setAlignment(Pos.CENTER_LEFT);

        GridPane formGrid = new GridPane();
        formGrid.setHgap(12);
        formGrid.setVgap(14);
        formGrid.add(lblSerial, 0, 0);
        formGrid.add(txtSerial, 1, 0);
        formGrid.add(lblName, 0, 1);
        formGrid.add(txtName, 1, 1);
        formGrid.add(lblType, 0, 2);
        formGrid.add(txtType, 1, 2);

        HBox buttonRow = new HBox(16, btnSearch, btnClear);
        buttonRow.setAlignment(Pos.CENTER_LEFT);
        buttonRow.setPadding(new Insets(12, 0, 0, 0));

        leftPanel.getChildren().addAll(searchHeading, radioRow, new Separator(), formGrid, buttonRow, statusLabel);


        VBox rightPanel = new VBox(14);
        rightPanel.setPadding(new Insets(6, 8, 0, 18));
        VBox.setVgrow(toyListView, Priority.ALWAYS);

        toyListView.setStyle("-fx-control-inner-background: #ffffff; -fx-border-color: #cbd5e0;");

        HBox buyBar = new HBox(btnBuy);
        buyBar.setAlignment(Pos.CENTER);
        buyBar.setPadding(new Insets(4, 0, 0, 0));

        rightPanel.getChildren().addAll(toyListView, buyBar);

        view.setLeft(leftPanel);
        view.setCenter(rightPanel);
    }

    private void wireEvents() {
        searchGroup.selectedToggleProperty().addListener((obs, oldToggle, newToggle) -> updateActiveSearchFieldStyle());

        btnSearch.setOnAction(this::handleSearch);
        btnClear.setOnAction(this::handleClear);
        btnBuy.setOnAction(this::handleBuy);
//Enter to search
        txtSerial.setOnAction(this::handleSearch);
        txtName.setOnAction(this::handleSearch);
        txtType.setOnAction(this::handleSearch);
    }

    private void updateActiveSearchFieldStyle() {
        boolean serialSelected = rbSerial.isSelected();
        boolean nameSelected = rbName.isSelected();
        boolean typeSelected = rbType.isSelected();

        lblSerial.setStyle(serialSelected ? ACTIVE_LABEL_STYLE : NORMAL_LABEL_STYLE);
        lblName.setStyle(nameSelected ? ACTIVE_LABEL_STYLE : NORMAL_LABEL_STYLE);
        lblType.setStyle(typeSelected ? ACTIVE_LABEL_STYLE : NORMAL_LABEL_STYLE);

        txtSerial.setDisable(!serialSelected);
        txtName.setDisable(!nameSelected);
        txtType.setDisable(!typeSelected);

        if (serialSelected) {
            txtSerial.requestFocus();
        } else if (nameSelected) {
            txtName.requestFocus();
        } else if (typeSelected) {
            txtType.requestFocus();
        }
    }

    private void handleSearch(ActionEvent event) {
        String query;
        String searchtype;

        if (rbSerial.isSelected()) {
            searchtype = "Serial Number";
            query = txtSerial.getText();
        } else if (rbName.isSelected()) {
        	searchtype = "Name";
            query = txtName.getText();
        } else {
        	searchtype = "Type";
            query = txtType.getText();
        }

        if (query.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Missing Search Input",
                    "Please enter a " + searchtype + " before searching.");
            return;
        }

        List<Toy> results = controller.searchToys(searchtype, query);
        toyItems.setAll(results);
        statusLabel.setText("Found " + results.size() + " toy(s) by " + searchtype + ".");
    }

    private void handleClear(ActionEvent event) {
        txtSerial.clear();
        txtName.clear();
        txtType.clear();
        rbSerial.setSelected(true);
        updateActiveSearchFieldStyle();
        refreshInventory();
        statusLabel.setText("Cleared filters. Showing full inventory.");
    }

    private void handleBuy(ActionEvent event) {
        Toy selected = toyListView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert(Alert.AlertType.INFORMATION, "No Toy Selected",
                    "Select a toy from the list first, then click Buy.");
            return;
        }

        boolean purchased = controller.buyToy(selected);
        if (purchased) {
            toyListView.refresh();
            statusLabel.setText("Purchased 1x \"" + selected.getName() + "\". Remaining: "
                    + selected.getAvailableCount());
            showAlert(Alert.AlertType.INFORMATION, "Purchase Complete",
                    "Bought \"" + selected.getName() + "\" (SN: " + selected.getSerialNumber() + ").");
        } else {
            showAlert(Alert.AlertType.WARNING, "Out of Stock",
                    "\"" + selected.getName() + "\" has no remaining stock.");
        }
    }


    public void refreshInventory() {
        List<Toy> allToys = controller.getToys();
        toyItems.setAll(allToys);
        statusLabel.setText("There are " + allToys.size() + " toy(s) in inventory.");
    }

    private String formatToyForDisplay(Toy toy) {
        return String.format("[%s] %s | Type: %s | Brand: %s | $%.2f | Stock: %d | Age: %s",
                toy.getSerialNumber(),
                toy.getName(),
                toy.getClass().getSimpleName(),
                toy.getBrand(),
                toy.getPrice(),
                toy.getAvailableCount(),
                toy.getAgeAppropriate());
    }

    private void styleButton(Button button, String bgHex, String textHex) {
        button.setStyle("-fx-background-color: " + bgHex + "; -fx-text-fill: " + textHex
                + "; -fx-border-color: #a0aec0; -fx-border-radius: 3; -fx-background-radius: 3; -fx-cursor: hand;");
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }


    public BorderPane getView() {
        return view;
    }



    public BorderPane getView() {
        return view;
    }
}
