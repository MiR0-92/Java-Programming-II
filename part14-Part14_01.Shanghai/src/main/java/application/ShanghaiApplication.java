package application;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.stage.Stage;

public class ShanghaiApplication extends Application{

    @Override
    public void start(Stage window){
        
        NumberAxis xAxis = new NumberAxis(2006,2018,4);
        NumberAxis yAxis = new NumberAxis(0,100,5);
        xAxis.setTickUnit(2);
        xAxis.setLabel("Year");
        yAxis.setLabel("Ranking");
        LineChart<Number, Number> lineChart =new LineChart<>(xAxis,yAxis);
        lineChart.setPrefSize(640, 480);
        lineChart.setTitle("University of Helsinki, Shanghai ranking");
        XYChart.Series hskData = new XYChart.Series();
        lineChart.setLegendVisible(false);
        hskData.getData().add(new XYChart.Data(2007,73));
        hskData.getData().add(new XYChart.Data(2008,68));
        hskData.getData().add(new XYChart.Data(2009,72));
        hskData.getData().add(new XYChart.Data(2010,72));
        hskData.getData().add(new XYChart.Data(2011,74));
        hskData.getData().add(new XYChart.Data(2012,73));
        hskData.getData().add(new XYChart.Data(2013,76));
        hskData.getData().add(new XYChart.Data(2014,73));
        hskData.getData().add(new XYChart.Data(2015,67));
        hskData.getData().add(new XYChart.Data(2016,56));
        hskData.getData().add(new XYChart.Data(2017,56));
        lineChart.getData().add(hskData);

        Scene view = new Scene(lineChart,400,300);
        window.setTitle("LineChartPractise");
        window.setScene(view);
        window.show();
    }
    public static void main(String[] args) {
        launch(ShanghaiApplication.class);
    }

}
