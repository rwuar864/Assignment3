package application;
import controller.InventoryManager;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import view.AppMenu;
import view.MainView;

public class AppDriver extends Application {
	private static final double WINDOW_WIDTH = 999;
    private static final double WINDOW_HEIGHT = 670;

 
     
    public void start(Stage primaryStage) {
        InventoryManager controller = new InventoryManager();
        MainView mainView = new MainView(controller);

        Scene scene = new Scene(mainView.getRoot(), WINDOW_WIDTH, WINDOW_HEIGHT);

        primaryStage.setTitle("Toy Store Inventory Management");
        primaryStage.setScene(scene);
        primaryStage.show();
        
    }

public static void main(String[] args) {
	launch(args);
}
}
