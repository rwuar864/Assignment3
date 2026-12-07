package view;

import controller.InventoryManager;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.fxml.FXMLLoader;
import java.io.IOException;
import controller.AddRemoveController;

/**
 * Main layout container for the JavaFX Toy Store interface.
 */
public class MainView {

    private final BorderPane root;
    private final InventoryManager controller;
    private final SearchTab searchTab;

    /**
     * Constructs the main view with a reference to the inventory controller.
     *
     * @param controller the controller coordinating model and view operations
     */
    public MainView(InventoryManager controller) {
        this.controller = controller;
        this.root = new BorderPane();
        this.searchTab = new SearchTab(controller);
        buildLayout();
    }

    private void buildLayout() {
        root.setStyle("-fx-background-color: #f4f5f7; -fx-font-family: 'Segoe UI', Arial, sans-serif;");

        TabPane tabPane = new TabPane();
        tabPane.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);

        Tab homeTab = new Tab("Home", searchTab.getView());
        Tab manageTab = new Tab("Add / Remove", loadAddRemoveView());

        tabPane.getTabs().addAll(homeTab, manageTab);

        Label welcomeLabel = new Label("Welcome To Toy Store Company");
        welcomeLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #1f2933;");

        VBox topHeader = new VBox(8, tabPane, welcomeLabel);
        topHeader.setAlignment(Pos.CENTER);
        topHeader.setPadding(new Insets(0, 0, 12, 0));

        root.setTop(topHeader);
        root.setCenter(searchTab.getView());

        tabPane.getSelectionModel().selectedItemProperty().addListener((obs, oldTab, newTab) -> {
            if (newTab != null && newTab.getContent() != null) {
                root.setCenter(newTab.getContent());
                if (newTab == homeTab) {
                    searchTab.refreshInventory();
                }
            }
        });
    }

    private Parent loadAddRemoveView() {
    try {
        FXMLLoader loader = new FXMLLoader(
            getClass().getResource("/view/AddRemoveView.fxml")
        );

        Parent view = loader.load();

        AddRemoveController addRemoveController = loader.getController();
        addRemoveController.setInventoryManager(controller);

        return view;

    } catch (IOException e) {
        e.printStackTrace();
        return new VBox(new Label("Could not load Add/Remove interface."));
    }
}



    private VBox buildPlaceholder(String message) {
        VBox box = new VBox(new Label(message));
        box.setAlignment(Pos.CENTER);
        box.setPadding(new Insets(24));
        return box;
    }


    public Parent getRoot() {
        return root;
    }
}