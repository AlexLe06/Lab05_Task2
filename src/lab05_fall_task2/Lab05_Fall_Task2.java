/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab05_fall_task2;

import java.util.HashMap;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 *
 * @author tanal
 */
public class Lab05_Fall_Task2 extends Application {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        GridPane root = new GridPane();
        root.setHgap(10);
        root.setVgap(10);
        root.setPadding(new Insets(10, 10, 10, 10));
        
        double MIN = 0.0, MAX = 20.0, INITIAL = 0.0;
        final double SLIDER_WIDTH = 300.0;
        final double MAJOR_TICK_UNIT = 5;
        final int MINOR_TICK_COUNT = 4;
        
        Label subtotal = new Label("Subtotal: ");
        Label tax = new Label("Tax: ");
        Label tip = new Label("Tip: ");
        Label total = new Label("Total: ");
        VBox vbox = new VBox(subtotal, tip, tax, total);
        vbox.setSpacing(10);
        
        HashMap<String, Double> foodsPriceMap = new HashMap<>();
        String[] foods = {"Coffee", "Tea", "Soft Drink", "Water", "Milk", "Juice",
            "Soup", "Salad", "Spring Rolls", "Garlic Bread", "Chips and Salsa",
            "Steak", "Grilled Chicken", "Chicken Alfredo", "Turkey Club", "Shrimp Scampi", "Pasta", "Fish and Chips",
            "Apple Pie", "Carrot Cake", "Mud Pie", "Pudding", "Apple Crisp"};
        
        double[] prices = {2.50, 2.00, 1.75, 2.95, 1.5, 2.5, 4.5, 
            3.75, 5.25, 3, 6.95, 15, 13.5, 13.95, 11.90, 
            18.99, 11.75,12.75, 5.95, 4.5, 4.75, 3.25, 5.98};
        
        for (int i = 0;i < foods.length; i++) {
            foodsPriceMap.put(foods[i], prices[i]);
        }
        
        ComboBox<String> beverage = createComboBox("Select Beverage", 6);
        ComboBox<String> appetizer =  createComboBox("Select Appetizer", 5);
        ComboBox<String> mainCourse =  createComboBox("Select Main Course", 7);
        ComboBox<String> dessert =  createComboBox("Select dessert", 5);
        beverage.getItems().addAll("Coffee", "Tea", "Soft Drink", "Water", "Milk", "Juice");
        appetizer.getItems().addAll("Soup", "Salad", "Spring Rolls", "Garlic Bread", "Chips and Salsa");
        mainCourse.getItems().addAll("Steak", "Grilled Chicken", "Chicken Alfredo", "Turkey Club", "Shrimp Scampi", "Pasta", "Fish and Chips");
        dessert.getItems().addAll("Apple Pie", "Carrot Cake", "Mud Pie", "Pudding", "Apple Crisp");
        
        Slider slider = new Slider(MIN, MAX, INITIAL);
        slider.setShowTickMarks(true);
        slider.setMajorTickUnit(MAJOR_TICK_UNIT);
        slider.setMinorTickCount(MINOR_TICK_COUNT);
        slider.setShowTickLabels(true);
        slider.setSnapToTicks(true);
        slider.setPrefWidth(100);
        
        Button calculateTotal = new Button("Calculate");
        Button clearBill = new Button("Clear");
        HBox hbox = new HBox(calculateTotal, clearBill);
        hbox.setSpacing(20);
        
        calculateTotal.setOnAction(e -> {
           if (beverage.getValue() != null && 
                   appetizer.getValue() != null &&
                   mainCourse.getValue() != null &&
                   dessert.getValue() != null) {
                double subtotalResult = foodsPriceMap.get(beverage.getValue()) + 
                        foodsPriceMap.get(appetizer.getValue()) +
                        foodsPriceMap.get(mainCourse.getValue()) +
                        foodsPriceMap.get(dessert.getValue());
                double tipResult = subtotalResult * (slider.getValue() / 100);
                double taxResult = subtotalResult * (14.975 / 100);
                double totalResult = subtotalResult + tipResult + taxResult;
                
                subtotal.setText(String.format("Subotal: %.2f$", subtotalResult));
                tip.setText(String.format("Tip: %.2f$", tipResult));
                tax.setText(String.format("Tax: %.2f$", taxResult));
                total.setText(String.format("Total: %.2f$", totalResult));
           } 
        });
        
         clearBill.setOnAction(e -> {
            beverage.setValue(null);
            appetizer.setValue(null);
            mainCourse.setValue(null);
            dessert.setValue(null);
            slider.setValue(0);
            subtotal.setText("Subtotal: 0.00$");
            tip.setText("Tip: 0.00$");
            tax.setText("Tax: 0.00$");
            total.setText("Total: 0.00$");
        });
         
        root.add(new Label("Select Beverage: "), 0, 1);
        root.add(beverage, 1, 1);
        root.add(new Label("Select Appetizer: "), 0, 2);
        root.add(appetizer, 1, 2);
        root.add(new Label("Select Main Course: "), 0, 3);
        root.add(mainCourse, 1, 3);
        root.add(new Label("Select Dessert: "), 0, 4);
        root.add(dessert, 1, 4);
        root.add(new Label("Add tip: "), 0, 5);
        root.add(slider, 1, 5);
        root.add(hbox, 0, 6);
        root.add(vbox, 0, 7);
        
        Scene scene = new Scene(root, 400, 500);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    
    private ComboBox<String> createComboBox(String promptText, int rowCount) {
        ComboBox<String> comboBox = new ComboBox<>();
        comboBox.setPromptText(promptText);
        comboBox.setEditable(true);
        comboBox.setVisibleRowCount(rowCount);
        return comboBox;
    }
    
    private HBox createHBox(Label label, ComboBox comboBox) {
        HBox hbox = new HBox(label, comboBox);
        hbox.setSpacing(10);
        return hbox;
    }
}
