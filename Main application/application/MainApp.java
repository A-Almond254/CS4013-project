package application;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

import service.StudentService;
import ui.DashboardView;
import ui.NavigationManager;

public class MainApp extends Application
{
    @Override
    public void start(Stage stage)
    {
        NavigationManager.setStage(stage);

        /*
         * SHARED SERVICES
         *
         * Create one instance of each service here and pass them to the views that require them.
         *
         * TEAM INTEGRATION POINT:
         *
         * Add:
         * ProgrammeService
         * ModuleService
         * ResultService
         * TranscriptService
         * ProgressionService
         * CSVService
         */

        StudentService studentService =
                new StudentService();

        DashboardView dashboard =
                new DashboardView(studentService);

        Scene scene = new Scene(
                dashboard.getView(),
                900,
                600
        );

        stage.setTitle("UL Student Records System");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args)
    {
        launch(args);
    }
}