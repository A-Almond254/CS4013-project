package ui;

import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;

import service.ProgrammeService;
import service.StudentService;

public class DashboardView
{
    private VBox root;

    private StudentService studentService;
    private ProgrammeService programmeService;

    public DashboardView(
            StudentService studentService,
            ProgrammeService programmeService)
    {
        this.studentService = studentService;
        this.programmeService = programmeService;

        root = new VBox(15);
        root.setPadding(new Insets(20));

        Button studentButton =
                new Button("Manage Students");

        Button programmeButton =
                new Button("Manage Programmes");

        Button moduleButton =
                new Button("Manage Modules");

        Button resultButton =
                new Button("Record Results");

        Button transcriptButton =
                new Button("Generate Transcript");

        Button progressionButton =
                new Button("Progression Status");

        studentButton.setOnAction(e ->
                NavigationManager.navigateTo(
                        new StudentView(
                                studentService,
                                programmeService)
                                .getView()
                ));

        /*
         * TEAM INTEGRATION POINT
         *
         * Connect to teammate views when available:
         *
         * ProgrammeView
         * ModuleView
         * ResultView
         * TranscriptView
         * ProgressionView
         */

        programmeButton.setOnAction(
            e -> System.out.println(
                    "Programme View Not Yet Connected"));

        moduleButton.setOnAction(
            e -> System.out.println(
                    "Module View Not Yet Connected"));

        resultButton.setOnAction(
            e -> System.out.println(
                    "Result View Not Yet Connected"));

        transcriptButton.setOnAction(
            e -> System.out.println(
                    "Transcript View Not Yet Connected"));

        progressionButton.setOnAction(
            e -> System.out.println(
                    "Progression View Not Yet Connected"));

        root.getChildren().addAll(
                studentButton,
                programmeButton,
                moduleButton,
                resultButton,
                transcriptButton,
                progressionButton
        );
    }

    public Parent getView()
    {
        return root;
    }
}