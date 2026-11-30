package ui;

import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;

import model.Programme;
import model.Student;

import service.ProgrammeService;
import service.StudentService;

public class StudentView
{
    private GridPane root;

    private TextField idField;
    private TextField nameField;

    private ComboBox<Programme> programmeBox;

    private TextArea displayArea;

    private StudentService studentService;
    private ProgrammeService programmeService;

    public StudentView(
            StudentService studentService,
            ProgrammeService programmeService)
    {
        this.studentService = studentService;
        this.programmeService = programmeService;

        root = new GridPane();

        root.setPadding(new Insets(20));
        root.setHgap(10);
        root.setVgap(10);

        idField = new TextField();
        nameField = new TextField();

        programmeBox = new ComboBox<>();

        programmeBox.getItems().addAll(
                programmeService.getProgrammes()
        );

        displayArea = new TextArea();
        displayArea.setEditable(false);

        Button addButton =
                new Button("Add Student");

        Button backButton =
                new Button("Back");

        root.add(
                new Label("Student ID"),
                0,
                0);

        root.add(
                idField,
                1,
                0);

        root.add(
                new Label("Student Name"),
                0,
                1);

        root.add(
                nameField,
                1,
                1);

        root.add(
                new Label("Programme"),
                0,
                2);

        root.add(
                programmeBox,
                1,
                2);

        root.add(
                addButton,
                1,
                3);

        root.add(
                backButton,
                1,
                4);

        root.add(
                displayArea,
                0,
                5,
                2,
                1);

        addButton.setOnAction(e ->
        {
            try
            {
                Programme programme =
                        programmeBox.getValue();

                Student student =
                        new Student(
                                idField.getText(),
                                nameField.getText(),
                                programme
                        );

                studentService.addStudent(
                        student);

                updateDisplay();

                idField.clear();
                nameField.clear();
                programmeBox.getSelectionModel()
                            .clearSelection();
            }
            catch (IllegalArgumentException ex)
            {
                displayArea.appendText(
                        "ERROR: "
                        + ex.getMessage()
                        + "\n");
            }
        });

        backButton.setOnAction(e ->
                NavigationManager.navigateTo(
                        new DashboardView(
                                studentService,
                                programmeService)
                                .getView()
                ));

        updateDisplay();
    }

    private void updateDisplay()
    {
        displayArea.clear();

        for (Student student :
                studentService.getStudents())
        {
            String programmeText =
                    student.getProgramme() == null
                    ? "Unregistered"
                    : student.getProgramme()
                             .getCode();

            displayArea.appendText(
                    student.getId()
                    + " | "
                    + student.getName()
                    + " | "
                    + programmeText
                    + "\n");
        }
    }

    public Parent getView()
    {
        return root;
    }
}