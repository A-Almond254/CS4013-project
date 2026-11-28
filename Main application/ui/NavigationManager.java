package ui;

import javafx.scene.Parent;
import javafx.stage.Stage;

public class NavigationManager
{
    private static Stage stage;

    private NavigationManager()
    {
    }

    public static void setStage(Stage primaryStage)
    {
        stage = primaryStage;
    }

    public static void navigateTo(Parent root)
    {
        stage.getScene().setRoot(root);
    }
}
