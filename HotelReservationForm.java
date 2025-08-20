package application;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class HotelReservationForm extends Application {

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Hotel Management System");

        // Title Label
        Label titleLabel = new Label("Hotel Management System");
        titleLabel.setStyle(
            "-fx-font-size: 20px; " +
            "-fx-font-weight: bold; " +
            "-fx-text-fill: white; " +
            "-fx-background-color: #2A73CC; " +
            "-fx-padding: 12px; " +
            "-fx-alignment: center;"
        );
        titleLabel.setMaxWidth(Double.MAX_VALUE);

        // Input Fields
        TextField surnameField = new TextField();
        TextField otherNameField = new TextField();
        TextField phoneField = new TextField();
        TextField addressField = new TextField();

        ComboBox<String> occupationBox = new ComboBox<>();
        occupationBox.getItems().addAll("Doctor", "Engineer", "Business Man", "Lawyer", "Others");

        ComboBox<String> roomTypeBox = new ComboBox<>();
        roomTypeBox.getItems().addAll("Single", "Double", "Deluxe");

        DatePicker checkinDate = new DatePicker();
        DatePicker checkoutDate = new DatePicker();

        Button submitButton = new Button("Submit Reservation");
        submitButton.setStyle(
            "-fx-background-color: #28A745; " +
            "-fx-text-fill: white; " +
            "-fx-font-weight: bold;"
        );

        Label statusLabel = new Label();
        statusLabel.setStyle("-fx-font-weight: bold;");

        // Form layout
        GridPane formGrid = new GridPane();
        formGrid.setPadding(new Insets(20));
        formGrid.setVgap(12);
        formGrid.setHgap(10);

        String labelStyle = "-fx-text-fill: #003366; -fx-font-size: 14px;";

        formGrid.add(new Label("Surname:") {{ setStyle(labelStyle); }}, 0, 0);
        formGrid.add(surnameField, 1, 0);
        formGrid.add(new Label("Othername:") {{ setStyle(labelStyle); }}, 0, 1);
        formGrid.add(otherNameField, 1, 1);
        formGrid.add(new Label("Phone No:") {{ setStyle(labelStyle); }}, 0, 2);
        formGrid.add(phoneField, 1, 2);
        formGrid.add(new Label("Address:") {{ setStyle(labelStyle); }}, 0, 3);
        formGrid.add(addressField, 1, 3);
        formGrid.add(new Label("Occupation:") {{ setStyle(labelStyle); }}, 0, 4);
        formGrid.add(occupationBox, 1, 4);
        formGrid.add(new Label("Room Type:") {{ setStyle(labelStyle); }}, 0, 5);
        formGrid.add(roomTypeBox, 1, 5);
        formGrid.add(new Label("Date Checkin:") {{ setStyle(labelStyle); }}, 0, 6);
        formGrid.add(checkinDate, 1, 6);
        formGrid.add(new Label("Expected Checkout Date:") {{ setStyle(labelStyle); }}, 0, 7);
        formGrid.add(checkoutDate, 1, 7);
        formGrid.add(submitButton, 1, 8);
        formGrid.add(statusLabel, 1, 9);

        VBox layout = new VBox(10);
        layout.setStyle("-fx-background-color: #F4F9FF;");
        layout.getChildren().addAll(titleLabel, formGrid);

        submitButton.setOnAction(e -> {
            if (surnameField.getText().isEmpty() || otherNameField.getText().isEmpty()
                    || phoneField.getText().isEmpty() || addressField.getText().isEmpty()
                    || occupationBox.getValue() == null || roomTypeBox.getValue() == null
                    || checkinDate.getValue() == null || checkoutDate.getValue() == null) {
                statusLabel.setText("❌ Please fill all the fields.");
                statusLabel.setStyle("-fx-text-fill: red;");
            } else {
                statusLabel.setText("✅ Reservation Submitted Successfully!");
                statusLabel.setStyle("-fx-text-fill: green;");
            }
        });

        Scene scene = new Scene(layout, 520, 540);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
