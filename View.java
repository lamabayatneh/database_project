package application;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.io.File;


public class View extends Application {
    private Sll<Student> students;
    private Node<Student> curr;
    private TextField nfield = new TextField();
    private TextField afield = new TextField();
    private TextField idfield = new TextField();
    private TextField avgfield = new TextField();
    private Button nexbutton = new Button("Next");
    private TableView<Student> table = new TableView<>();
    private ObservableList<Student> stuList = FXCollections.observableArrayList();

    @Override
    public void start(Stage primaryStage) {
        File file = new File("student.txt");
        students = Filereader.uploadStudentsFromFile(file);
        curr = students.getFirst();
        loadStudentList();


        TableColumn<Student, String> name = new TableColumn<>("Name");
        name.setCellValueFactory(new PropertyValueFactory<>("name"));

        TableColumn<Student, Integer> age = new TableColumn<>("Age");
        age.setCellValueFactory(new PropertyValueFactory<>("age"));

        TableColumn<Student, String> id = new TableColumn<>("ID");
        id.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Student, Double> avg = new TableColumn<>("Average");
        avg.setCellValueFactory(new PropertyValueFactory<>("avg"));
        table.getColumns().addAll(name, age, id, avg);
        
        table.setItems(stuList);

        Button sortage = new Button("Sort by Age");        
        Button sortavg = new Button("Sort by Average");
        
        HBox hb = new HBox(40);
        hb.getChildren().addAll(sortage,sortavg);
        hb.setAlignment(Pos.CENTER);
        hb.setPadding(new Insets(10));

        sortage.setOnAction(e -> 
                                  stuList.sort((s1, s2) ->        
        Integer.compare(s1.getAge(), s2.getAge()))
                                  );
        
        sortavg.setOnAction(e ->
                                   stuList.sort((s1, s2) -> 
        Double.compare(s1.getAvg(), s2.getAvg()))
                                );


        HBox hb1 = new HBox(60);
        Label l1 = new Label("Name:");
        l1.setFont(new Font("Arial", 14));
        hb1.getChildren().addAll(l1, nfield);
        hb1.setAlignment(Pos.CENTER);

        HBox hb2 = new HBox(60);
        Label l2 = new Label("Age:");
        l2.setFont(new Font("Arial", 14));
        hb2.getChildren().addAll(l2, afield);
        hb2.setAlignment(Pos.CENTER);

        HBox hb3 = new HBox(60);
        Label l3 = new Label("ID:");
        l3.setFont(new Font("Arial", 14));
        hb3.getChildren().addAll(l3, idfield);
        hb3.setAlignment(Pos.CENTER);

        HBox hb4 = new HBox(60);
        Label l4 = new Label("Average:");
        l4.setFont(new Font("Arial", 14));
        hb4.getChildren().addAll(l4, avgfield);
        hb4.setAlignment(Pos.CENTER);

        nexbutton.setPrefWidth(150);
        nexbutton.setPrefHeight(40);

        VBox des = new VBox(40);
        des.getChildren().addAll(hb1, hb2, hb3, hb4, nexbutton);
        des.setAlignment(Pos.CENTER);

        Tab tab1 = new Tab("view Studen");
        tab1.setContent(des);

        Tab tab2 = new Tab("Table view students");
        VBox tableout = new VBox(10, hb,table);
        tab2.setContent(tableout);

        TabPane tabPane = new TabPane();
        tabPane.getTabs().addAll(tab1, tab2);

        nexbutton.setOnAction(e -> 
                nextStudent()
        );

        Scene scene = new Scene(tabPane, 700, 500);
        primaryStage.setTitle("Student Viewer");
        primaryStage.setScene(scene);
        primaryStage.show();

        viewStudent();
    }

    private void loadStudentList() {
        Node<Student> curr = students.getFirst();
        while (curr!= null) {
            stuList.add(curr.getData());
            curr = curr.next;
        }
    }

    private void viewStudent() {
        if (curr != null) {
            Student s = curr.getData();
            nfield.setText(s.getName());
            afield.setText(String.valueOf(s.getAge()));
            idfield.setText(s.getId());
            avgfield.setText(String.valueOf(s.getAvg()));
        }
    }

    private void nextStudent() {
        if (curr != null && curr.next != null) {
            curr = curr.next;
            viewStudent();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
