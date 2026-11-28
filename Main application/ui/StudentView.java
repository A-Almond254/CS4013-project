package ui;

import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;

import model.Programme;
import model.Student;
import service.StudentService;

public class StudentView
{
    private GridPane root;

    private TextField idField;
    private TextField nameField;

    private TextArea displayArea;

    private StudentService studentService;

    public StudentView(StudentService studentService)
    {
        this.studentService = studentService;

        root = new GridPane();

        root.setPadding(new Insets(20));
        root.setHgap(10);
        root.setVgap(10);

        idField = new TextField();
        nameField = new TextField();

        displayArea = new TextArea();
        displayArea.setEditable(false);

        Button addButton =
                new Button("Add Student");

        Button backButton =
                new Button("Back");

        root.add(new Label("Student ID"),0,0);
        root.add(idField,1,0);

        root.add(new Label("Student Name"),0,1);
        root.add(nameField,1,1);

        root.add(addButton,1,2);
        root.add(backButton,1,3);

        root.add(displayArea,0,4,2,1);

        addButton.setOnAction(e ->
        {
            /*
             * TEAM INTEGRATION POINT
             *
             * Replace placeholder Programme with actual
             * Programme selected from ProgrammeService.
             */

            Programme programme =
                    new Programme(
                            "TEMP",
                            "Temporary Programme"
                    );

            Student student =
                    new Student(
                            idField.getText(),
                            nameField.getText(),
                            programme
                    );

            /*
             * TEAM INTEGRATION POINT
             *
             * Call validation service here.
             *
             * Example:
             * StudentValidator.validate(student);
             */

            studentService.addStudent(student);

            updateDisplay();

            idField.clear();
            nameField.clear();
        });

        backButton.setOnAction(e ->
                NavigationManager.navigateTo(
                        new DashboardView(
                                studentService)
                                .getView()));

        updateDisplay();
    }

    private void updateDisplay()
    {
        displayArea.clear();

        /*
         * TEAM INTEGRATION POINT
         *
         * Later retrieve students from repository
         * or CSV system instead of memory.
         */

        for(Student student :
                studentService.getStudents())
        {
            displayArea.appendText(
                    student.getId()
                            + " - "
                            + student.getName()
                            + "\n");
        }
    }

    public Parent getView()
    {
        return root;
    }
}