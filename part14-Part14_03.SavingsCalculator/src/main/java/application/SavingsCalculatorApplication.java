package application;

import java.util.ArrayList;
import java.util.Collections;

import javafx.application.Application;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class SavingsCalculatorApplication extends Application {

    Label showSelectedAmount = new Label("25");
    Label showSelectedInterest = new Label("0%");

    @Override
    public void start(Stage view) {

        NumberAxis xAxis = new NumberAxis(0, 30, 1);
        NumberAxis yAxis = new NumberAxis();
        LineChart<Number, Number> lineChart = new LineChart<>(xAxis, yAxis);
        XYChart.Series monthlySavingsData = new XYChart.Series<>();
        XYChart.Series monthlySavingsDataWithInterest = new XYChart.Series<>();

        Slider monthlySavigsSlider = new Slider(25, 250, 125);

        Slider anualSlider = new Slider(0, 10, 0);
        anualSlider.setMajorTickUnit(1);
        anualSlider.setShowTickLabels(true);
        anualSlider.setShowTickMarks(true);
        anualSlider.setMaxSize(400, 400);
        anualSlider.valueProperty().addListener(new ChangeListener<Number>() {

            @Override
            public void changed(ObservableValue<? extends Number> observable, Number oldValue, Number newValue) {
                
                monthlySavingsDataWithInterest.getData().clear();

                int selectedInterest = (int) anualSlider.getValue();
                int yearDeposit = (int) monthlySavigsSlider.getValue() * 12;
                double interestRate = (1 + (0.01 *selectedInterest));
                double balance = 0.0;

                showSelectedInterest.setText(Double.toString(selectedInterest) + "%");

                for (int index = 0; index <= 30; index++) {
                    monthlySavingsDataWithInterest.getData().add(new XYChart.Data(index, balance));

                    balance = (balance + yearDeposit) * interestRate;
                }

            }

        });
        monthlySavigsSlider.valueProperty().addListener(new ChangeListener<Number>() {

            @Override
            public void changed(ObservableValue<? extends Number> observable, Number oldValue, Number newValue) {

                monthlySavingsData.getData().clear();

                int selectedAmount = (int) monthlySavigsSlider.getValue();
                int yearlyDeposit = selectedAmount * 12;
                showSelectedAmount.setText(Integer.toString(selectedAmount));

                for (int index = 0; index <= 30; index++) {
                    int balance = yearlyDeposit * index;
                    monthlySavingsData.getData().add(new XYChart.Data<>(index, balance));
                }
            }

        });

        lineChart.setAnimated(false);
        lineChart.getData().addAll(monthlySavingsData, monthlySavingsDataWithInterest);

        monthlySavigsSlider.setMaxSize(400, 400);
        monthlySavigsSlider.setShowTickLabels(true);
        monthlySavigsSlider.setShowTickMarks(true);

        BorderPane layout = new BorderPane();
        VBox verticalComponent = new VBox();
        verticalComponent.setPadding(new Insets(20));

        BorderPane monthlySavigsSliderContainer = new BorderPane();
        monthlySavigsSliderContainer.setLeft(new Label("Monthly savings"));
        monthlySavigsSliderContainer.setCenter(monthlySavigsSlider);
        monthlySavigsSliderContainer.setRight(showSelectedAmount);

        BorderPane anualSliderContainer = new BorderPane();
        anualSliderContainer.setLeft(new Label("Yearly interest rate"));
        anualSliderContainer.setCenter(anualSlider);
        anualSliderContainer.setRight(showSelectedInterest);

        verticalComponent.getChildren().add(monthlySavigsSliderContainer);
        verticalComponent.getChildren().add(anualSliderContainer);

        layout.setTop(verticalComponent);
        layout.setCenter(lineChart);

        Scene scene = new Scene(layout, 640, 480);
        view.setTitle("Savings Calculator");
        view.setScene(scene);
        view.show();
    }

    public static void main(String[] args) {
        launch(SavingsCalculatorApplication.class);
    }

}
